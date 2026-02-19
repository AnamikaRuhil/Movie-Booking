package com.poc.moviebooking.responsedto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
@Builder
 public class BrowseShowsResponseDTO {

        private String movieName;
        private String town;
        private LocalDate date;
        private List<TheatreShowDTO> theatres;
}

