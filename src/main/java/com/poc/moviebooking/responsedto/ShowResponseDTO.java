package com.poc.moviebooking.responsedto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class ShowResponseDTO {

    private Long showId;
    private String movieName;
    private String theatreName;
    private String town;
    private LocalDate showDate;
    private LocalTime showTime;
}
