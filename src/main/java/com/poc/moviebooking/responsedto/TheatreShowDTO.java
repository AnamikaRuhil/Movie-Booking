package com.poc.moviebooking.responsedto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
@Builder
public class TheatreShowDTO {

    private String theatreName;
    private List<LocalTime> showTimes;
}
