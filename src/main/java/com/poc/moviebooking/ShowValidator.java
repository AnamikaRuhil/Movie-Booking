package com.poc.moviebooking;


import com.poc.moviebooking.entity.Show;
import com.poc.moviebooking.exception.BadRequestException;
import com.poc.moviebooking.exception.RecordAlreadyExists;
import com.poc.moviebooking.exception.ResourceNotFoundException;
import com.poc.moviebooking.repository.MovieRepository;
import com.poc.moviebooking.repository.ShowRepository;
import com.poc.moviebooking.repository.TheatreRepository;
import com.poc.moviebooking.requestdto.ShowRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class ShowValidator {

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;

    private final ShowRepository showRepository;

    @Autowired
    public ShowValidator(MovieRepository movieRepository, TheatreRepository theatreRepository, ShowRepository showRepository) {
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.showRepository = showRepository;
    }


    public void validateBrowseRequest(String movieName, String town) {

        if (movieName == null || movieName.isBlank()) {
            throw new BadRequestException("Movie name must not be empty");
        }

        if (town == null || town.isBlank()) {
            throw new BadRequestException("Town must not be empty");
        }

        if (!movieRepository.existsByNameIgnoreCase(movieName)) {
            throw new ResourceNotFoundException("Movie not found: " + movieName);
        }

        if (!theatreRepository.existsByTownIgnoreCase(town)) {
            throw new ResourceNotFoundException("No theatres found in town: " + town);
        }
    }


    public void validateShowDate(LocalDate date) {

        if (date == null) {
            throw new BadRequestException("Show date must not be null");
        }

        if (date.isBefore(LocalDate.now())) {
            throw new BadRequestException("Show date cannot be in the past");
        }
    }

    public void validateCreateRequest(ShowRequestDTO request) {

        if (request == null) {
            throw new BadRequestException("Request must not be null");
        }

        if (request.getMovieId() == null) {
            throw new BadRequestException("Movie ID must not be null");
        }

        if (request.getTheatreId() == null) {
            throw new BadRequestException("Theatre ID must not be null");
        }

        if (request.getShowTime() == null) {
            throw new BadRequestException("Show time must not be null");
        }

        validateShowDate(request.getShowDate());
    }


    public void validateDuplicateShow(Long movieId, Long theatreId, LocalDate date, LocalTime time, Show existingShow) {

        boolean exists = showRepository
                .existsByMovieIdAndTheatreIdAndShowDateAndShowTime(
                        movieId, theatreId, date, time);

        if (exists) {

            if (existingShow != null &&
                    existingShow.getShowDate().equals(date) &&
                    existingShow.getShowTime().equals(time)) {
                return;
            }

            throw new RecordAlreadyExists("Show already exists for given time");
        }
    }
}
