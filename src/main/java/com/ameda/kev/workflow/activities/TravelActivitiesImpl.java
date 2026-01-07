package com.ameda.kev.workflow.activities;

import com.ameda.kev.workflow.dto.TravelRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
public class TravelActivitiesImpl implements TravelActivities{

    @Override
    public void bookFlight(TravelRequest request) {
        log.info(" Flight booked for user id: {} , destination : {}, travel date :{}",
                request.getUserId(),
                request.getDestination(),
                request.getTravelDate());
    }

    @Override
    public void bookHotel(TravelRequest request) {
        log.info("Hotel unit booked for user id: {} , destination : {}, travel date :{}",
                request.getUserId(),
                request.getDestination(),
                request.getTravelDate());
    }

    @Override
    public void bookCab(TravelRequest request) {
        log.info("Cab allocated for user id: {} , destination : {}, travel date :{}",
                request.getUserId(),
                request.getDestination(),
                request.getTravelDate());

        //simulate a failure to see the retry
//        throw new RuntimeException("Compensation in the works...");
    }

    @Override
    public void cancelBooking(TravelRequest travelRequest) {
        log.info(" Canceling booking for user : {} ", travelRequest.getUserId());
    }

    @Override
    public void confirmBooking(TravelRequest travelRequest) {
        log.info(" Booking confirmed for user : {}", travelRequest.getUserId());
    }
}
