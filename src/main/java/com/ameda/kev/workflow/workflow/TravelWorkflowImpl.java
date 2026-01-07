package com.ameda.kev.workflow.workflow;

import com.ameda.kev.workflow.activities.TravelActivities;
import com.ameda.kev.workflow.dto.TravelRequest;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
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

        travelActivities.bookFlight(travelRequest);
        travelActivities.bookHotel(travelRequest);
        travelActivities.bookCab(travelRequest);

        log.info("Travel booking completed for user :{}", travelRequest.getUserId());
    }
}
