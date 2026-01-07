package com.ameda.kev.workflow.workflow;

import com.ameda.kev.workflow.activities.TravelActivities;
import com.ameda.kev.workflow.dto.TravelRequest;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Saga;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.Workflow;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.Duration;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
public class TravelWorkflowImpl implements TravelWorkflow{
    private boolean isUserConfirmed = false;

    @SignalMethod
    public void sendConfirmationSignal(){
        log.info(" Received user signal confirmation");
        isUserConfirmed = true;
    }

    /**
    * By default, the Temporal contains some retry mechanism which we ought to override and provide our own
     * configurations.
    * */

    @Override
    public void bookTrip(TravelRequest travelRequest) {

        log.info(" Starting travel booking for user :{}",travelRequest.getUserId());

        TravelActivities travelActivities = Workflow.newActivityStub(TravelActivities.class,
                ActivityOptions.newBuilder()
                        .setRetryOptions(RetryOptions.newBuilder()
                                .setMaximumAttempts(3)
                                .build())
                        .setStartToCloseTimeout(Duration.ofSeconds(10))
                        .build());

        Saga.Options sagaOptions = new Saga.Options.Builder()
                .setParallelCompensation(false)
                        .build();

        Saga saga = new Saga(sagaOptions);

        try{
            travelActivities.bookFlight(travelRequest);
            saga.addCompensation(
                    ()-> travelActivities.cancelFlight(travelRequest));

            travelActivities.bookHotel(travelRequest);
            saga.addCompensation(
                    ()-> travelActivities.cancelHotel(travelRequest));

            travelActivities.bookCab(travelRequest);
            saga.addCompensation(
                    ()->travelActivities.cancelCab(travelRequest));

            // another advantage of the temporal is the ability to take care of the long-running tasks.
            // A case scenario is when a user is given 1 day to confirm their booking failure to which the booking is canceled.

            log.info(" Waiting for user confirmation for 2 minutes");
            boolean isConfirmed = Workflow.await(Duration.ofMinutes(2),
                    () -> isUserConfirmed);

            if(!isConfirmed){
                // cancel the booking
                log.info("User failed to confirm in 2 minutes, cancelling booking...");
                travelActivities.cancelBooking(travelRequest);
                return;
            }else {
                log.info(" User confirmed booking, proceeding to assign a cab");
                travelActivities.confirmBooking(travelRequest);
            }

        }catch (Exception ex){
            log.error("Error during travel booking for user : {} Initiation compensation", travelRequest.getUserId());
            saga.compensate();
        }

        log.info("Travel booking completed for user :{}", travelRequest.getUserId());

    }
}
