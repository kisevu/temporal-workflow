package com.ameda.kev.workflow.workflow;

import com.ameda.kev.workflow.dto.TravelRequest;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

/**
 * Author: kev.Ameda
 */
@WorkflowInterface
public interface TravelWorkflow {

    @WorkflowMethod
    void bookTrip(TravelRequest travelRequest);

    @SignalMethod
    void sendConfirmationSignal();
}

