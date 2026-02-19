package com.poc.moviebooking.service;

import com.poc.moviebooking.requestdto.ShowRequestDTO;
import com.poc.moviebooking.responsedto.BrowseShowsResponseDTO;
import com.poc.moviebooking.responsedto.ShowResponseDTO;
import java.time.LocalDate;


public interface ShowService {
    BrowseShowsResponseDTO browseShows(String movie, String town, LocalDate date);

    ShowResponseDTO  createShow(ShowRequestDTO request);

    ShowResponseDTO  updateShow(Long id, ShowRequestDTO request);

    void deleteShow(Long id);
}
