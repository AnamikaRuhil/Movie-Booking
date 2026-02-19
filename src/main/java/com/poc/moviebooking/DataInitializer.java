package com.poc.moviebooking;

import com.poc.moviebooking.entity.Movie;
import com.poc.moviebooking.entity.Theatre;
import com.poc.moviebooking.repository.MovieRepository;
import com.poc.moviebooking.repository.TheatreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;

    @Override
    public void run(String... args) {

        insertMovies();
        insertTheatres();

        System.out.println("Initial data inserted successfully!");
    }

    private void insertMovies() {

        if (movieRepository.count() > 0) return;

        List<Movie> movies = List.of(
                createMovie("3 Idiots"),
                createMovie("Dangal"),
                createMovie("Queen"),
                createMovie("The Lion King"),
                createMovie("Spiderman")
        );

        movieRepository.saveAll(movies);
    }

    private void insertTheatres() {

        if (theatreRepository.count() > 0) return;

        List<Theatre> theatres = List.of(
                createTheatre("PVR Saket", "Delhi"),
                createTheatre("PVR Inox", "Bengaluru"),
                createTheatre("Cinepolis Noida", "Noida"),
                createTheatre("PVR Cinemas", "Noida"),
                createTheatre("PVR Cinemas", "Bengaluru")
        );

        theatreRepository.saveAll(theatres);
    }

    private Movie createMovie(String name) {
        Movie movie = new Movie();
        movie.setName(name);
        return movie;
    }

    private Theatre createTheatre(String name, String town) {
        Theatre theatre = new Theatre();
        theatre.setName(name);
        theatre.setTown(town);
        return theatre;
    }
}