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
    void cancelFlight(TravelRequest request);
    void bookHotel(TravelRequest request);
    void cancelHotel(TravelRequest request);
    void bookCab(TravelRequest request);
    void cancelCab(TravelRequest request);
    void cancelBooking(TravelRequest travelRequest);
    void confirmBooking(TravelRequest travelRequest);

}
