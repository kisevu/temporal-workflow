package com.ameda.kev.workflow.activities;

import com.ameda.kev.workflow.dto.TravelRequest;
import io.temporal.activity.ActivityInterface;

/**
 * Author: kev.Ameda
 */
@ActivityInterface
public interface TravelActivities {

    //actions
    void bookFlight(TravelRequest request);
    void bookHotel(TravelRequest request);
    void bookCab(TravelRequest request);
    void cancelBooking(TravelRequest travelRequest);
    void confirmBooking(TravelRequest travelRequest);

}
