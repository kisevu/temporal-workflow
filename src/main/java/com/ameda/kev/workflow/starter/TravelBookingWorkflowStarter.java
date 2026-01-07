package com.ameda.kev.workflow.starter;

import com.ameda.kev.workflow.dto.TravelRequest;
import com.ameda.kev.workflow.workflow.TravelWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import org.springframework.stereotype.Component;

@Component
public class TravelBookingWorkflowStarter {

    private final WorkflowServiceStubs workflowServiceStubs;

    public TravelBookingWorkflowStarter(WorkflowServiceStubs workflowServiceStubs) {
        this.workflowServiceStubs = workflowServiceStubs;
    }

    /**
    * Starts a new travel booking workflow for the given request.
     * Initializes the workflow with a unique ID based on the user  and submits
    * */

    public void startWorkflow(TravelRequest travelRequest){
        WorkflowClient workflowClient = WorkflowClient.newInstance(workflowServiceStubs);

        TravelWorkflow travelWorkflow = workflowClient.newWorkflowStub(
                TravelWorkflow.class,
                WorkflowOptions.newBuilder()
                        .setTaskQueue("TRAVEL_TASK_QUEUE")
                        .setWorkflowId("travel_"+travelRequest.getUserId())
                        .build()
        );

        WorkflowClient.start(travelWorkflow::bookTrip,travelRequest);
    }

}
