package com.poc.moviebooking.repository;

import com.poc.moviebooking.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    List<Show> findByMovieNameIgnoreCaseAndTheatreTownIgnoreCase(  String movieName,String town);

    List<Show> findByMovieNameIgnoreCaseAndTheatreTownIgnoreCaseAndShowDate(String movieName, String town, LocalDate date);

    boolean existsByMovieIdAndTheatreIdAndShowDateAndShowTime(Long movieId, Long theatreId, LocalDate showDate, LocalTime showTime);

}
