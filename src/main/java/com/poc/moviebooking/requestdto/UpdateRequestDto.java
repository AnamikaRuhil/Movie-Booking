package com.poc.moviebooking.requestdto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class UpdateRequestDto {
    private LocalDate showDate;
    private LocalTime showTime;
}
