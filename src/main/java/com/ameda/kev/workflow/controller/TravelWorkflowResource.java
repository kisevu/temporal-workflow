package com.ameda.kev.workflow.controller;

import com.ameda.kev.workflow.dto.TravelRequest;
import com.ameda.kev.workflow.starter.TravelBookingWorkflowStarter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/confirm/{userId}")
    public ResponseEntity<String> confirm(@PathVariable("userId") String userId){
        starter.sendConfirmationSignal(userId);
        return ResponseEntity.ok("Booking confirmed by user");
    }
}
