package com.poc.moviebooking.repository;

import com.poc.moviebooking.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {
    boolean existsByTownIgnoreCase(String town);
}

