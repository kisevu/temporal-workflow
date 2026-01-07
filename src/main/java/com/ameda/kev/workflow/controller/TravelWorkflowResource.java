package com.ameda.kev.workflow.controller;

import com.ameda.kev.workflow.dto.TravelRequest;
import com.ameda.kev.workflow.starter.TravelBookingWorkflowStarter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: kev.Ameda
 */
@RestController
@RequestMapping("/travel")
public class TravelWorkflowResource {

    private final TravelBookingWorkflowStarter starter;

    public TravelWorkflowResource(TravelBookingWorkflowStarter starter) {
        this.starter = starter;
    }

    @PostMapping("/book")
    public ResponseEntity<String> bookTravel(@RequestBody TravelRequest travelRequest){
        starter.startWorkflow(travelRequest);
        return ResponseEntity.ok(" Travel booking workflow  started for user : "+ travelRequest.getUserId());
    }
}
