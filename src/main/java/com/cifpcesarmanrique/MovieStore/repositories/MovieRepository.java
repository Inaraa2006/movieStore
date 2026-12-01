package com.cifpcesarmanrique.MovieStore.repositories;

import com.cifpcesarmanrique.MovieStore.models.Movie;
import com.cifpcesarmanrique.MovieStore.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    List<Movie> findAllByOrderByTitleAsc();
}
