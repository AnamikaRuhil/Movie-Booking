package com.poc.moviebooking.requestdto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
@Data
public class ShowRequestDTO {

    @NotNull
    private LocalDate showDate;

    @NotNull
    private LocalTime showTime;

    @NotNull
    private Long movieId;

    @NotNull
    private Long theatreId;
}
