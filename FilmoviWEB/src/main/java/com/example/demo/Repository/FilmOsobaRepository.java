package com.example.demo.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import model.FilmOsoba;

public interface FilmOsobaRepository extends JpaRepository<FilmOsoba, Integer> {

    @Modifying
    @Transactional
    @Query("DELETE FROM FilmOsoba fo WHERE fo.film.idFilm = :idFilm")
    void deleteByFilm(@Param("idFilm") int idFilm);
}