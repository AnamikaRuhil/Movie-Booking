package com.poc.moviebooking.service.serviceImpl;


import com.poc.moviebooking.ShowValidator;
import com.poc.moviebooking.entity.Movie;
import com.poc.moviebooking.entity.Show;
import com.poc.moviebooking.entity.Theatre;
import com.poc.moviebooking.exception.ResourceNotFoundException;
import com.poc.moviebooking.repository.MovieRepository;
import com.poc.moviebooking.repository.ShowRepository;
import com.poc.moviebooking.repository.TheatreRepository;
import com.poc.moviebooking.requestdto.ShowRequestDTO;
import com.poc.moviebooking.responsedto.BrowseShowsResponseDTO;
import com.poc.moviebooking.responsedto.ShowResponseDTO;
import com.poc.moviebooking.responsedto.TheatreShowDTO;
import com.poc.moviebooking.service.ShowService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service

public class ShowServiceImpl implements ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;

    private final ShowValidator showValidator;

    private static final Logger log = LoggerFactory.getLogger(ShowServiceImpl.class);


    @Autowired
    public ShowServiceImpl(ShowRepository showRepository, MovieRepository movieRepository, TheatreRepository theatreRepository, ShowValidator showValidator) {
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.showValidator = showValidator;
    }


    @Override
    @Transactional(readOnly = true)
    public BrowseShowsResponseDTO browseShows(String movieName, String town, LocalDate date) {

        long startTime = System.currentTimeMillis();

        log.info("browseShows started: movie={}, town={}, date={}", movieName, town, date);

        showValidator.validateBrowseRequest(movieName, town);

        List<Show> shows = (date != null)
                ? showRepository.findByMovieNameIgnoreCaseAndTheatreTownIgnoreCaseAndShowDate(movieName, town, date)
                : showRepository.findByMovieNameIgnoreCaseAndTheatreTownIgnoreCase(movieName, town);

        if (shows.isEmpty()) {
            throw new ResourceNotFoundException("No shows available for given input");
        }

        List<TheatreShowDTO> theatreList = shows.stream()
                .collect(Collectors.groupingBy(s -> s.getTheatre().getName()))
                .entrySet()
                .stream()
                .map(entry -> TheatreShowDTO.builder()
                        .theatreName(entry.getKey())
                        .showTimes(
                                entry.getValue()
                                        .stream()
                                        .map(Show::getShowTime)
                                        .sorted()
                                        .toList())
                        .build())
                .toList();

        LocalDate responseDate = date;

        if (responseDate == null && !shows.isEmpty()) {
            responseDate = shows.get(0).getShowDate();
        }

        log.info("browseShows success. theatres={}, timeTaken={}ms", theatreList.size(), System.currentTimeMillis() - startTime);


        return BrowseShowsResponseDTO.builder()
                .movieName(movieName)
                .town(town)
                .date(responseDate)
                .theatres(theatreList)
                .build();
    }



    @Override
    @Transactional
    public ShowResponseDTO createShow(ShowRequestDTO request) {

        log.info("Create show started");

        showValidator.validateCreateRequest(request);

        Movie movie = getMovieById(request.getMovieId());
        Theatre theatre = getTheatreById(request.getTheatreId());

        showValidator.validateDuplicateShow(request.getMovieId(),
                                            request.getTheatreId(),
                                            request.getShowDate(),
                                            request.getShowTime(), null);

        Show show = new Show();
        show.setShowDate(request.getShowDate());
        show.setShowTime(request.getShowTime());
        show.setMovie(movie);
        show.setTheatre(theatre);

        return mapToDTO(showRepository.save(show));
    }



    @Override
    @Transactional
    public ShowResponseDTO updateShow(Long showId, ShowRequestDTO request) {

        log.info("updateShow request started");

        showValidator.validateShowDate(request.getShowDate());

        Show show = getShowById(showId);

       showValidator.validateDuplicateShow(
                show.getMovie().getId(),
                show.getTheatre().getId(),
                request.getShowDate(),
                request.getShowTime(),
                show
        );

        show.setShowDate(request.getShowDate());
        show.setShowTime(request.getShowTime());

        return mapToDTO(showRepository.save(show));
    }



    @Override
    @Transactional
    public void deleteShow(Long showId) {
            Show show = getShowById(showId);
            showRepository.delete(show);
    }




    private Movie getMovieById(Long movieId) {
        return movieRepository.findById(movieId)
                .orElseThrow(() -> {
                    log.warn("Movie not found: {}", movieId);
                    return new ResourceNotFoundException("Movie not found");
                });
    }

    private Theatre getTheatreById(Long theatreId) {
        return theatreRepository.findById(theatreId)
                .orElseThrow(() -> {
                    log.warn("Theatre not found: {}", theatreId);
                    return new ResourceNotFoundException("Theatre not found");
                });
    }

    private Show getShowById(Long showId) {
        return showRepository.findById(showId)
                .orElseThrow(() -> {
                    log.warn("Show not found: {}", showId);
                    return new ResourceNotFoundException("Show not found with id: " + showId);
                });
    }


    private ShowResponseDTO mapToDTO(Show show) {
        return ShowResponseDTO.builder()
                .showId(show.getId())
                .movieName(show.getMovie().getName())
                .theatreName(show.getTheatre().getName())
                .town(show.getTheatre().getTown())
                .showDate(show.getShowDate())
                .showTime(show.getShowTime())
                .build();
    }



}

