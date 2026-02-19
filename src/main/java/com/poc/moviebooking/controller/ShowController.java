package com.poc.moviebooking.controller;


import com.poc.moviebooking.requestdto.ShowRequestDTO;
import com.poc.moviebooking.responsedto.BrowseShowsResponseDTO;
import com.poc.moviebooking.responsedto.ShowResponseDTO;
import com.poc.moviebooking.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/shows")
public class ShowController {


    private final ShowService showService;
    @Autowired
    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @GetMapping("/browse")
    public ResponseEntity<BrowseShowsResponseDTO> browseShows(@RequestParam String movie,
                                                              @RequestParam String town,
                                                               @RequestParam(required = false)LocalDate date) {
        return ResponseEntity.ok(showService.browseShows(movie, town, date));
    }


    @PostMapping("/create")
    public ResponseEntity<ShowResponseDTO> createShow(@RequestBody ShowRequestDTO request) {
        return ResponseEntity.ok(showService.createShow(request));
    }


    @PutMapping("/update/{showId}")
    public ResponseEntity<ShowResponseDTO> updateShow(@PathVariable Long showId, @RequestBody ShowRequestDTO request) {
        return ResponseEntity.ok(showService.updateShow(showId, request));
    }

    @DeleteMapping("/delete/{showId}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long showId) {
          showService.deleteShow(showId);
          return ResponseEntity.noContent().build();
    }

}

