package com.ameda.kev.workflow.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Author: kev.Ameda
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class TravelRequest {
    private String userId;
    private String destination;
    private String travelDate;
}
