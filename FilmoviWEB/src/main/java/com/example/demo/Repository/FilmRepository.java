package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import model.Film;

public interface FilmRepository extends JpaRepository<Film, Integer> {

    List<Film> findByNazivContainingIgnoreCase(String naziv);

    @Query("SELECT f FROM Film f JOIN f.zanrs z WHERE z.naziv = :zanr")
    List<Film> findByZanr(@Param("zanr") String zanr);

    @Query("SELECT DISTINCT f FROM Film f JOIN f.filmOsobas fo JOIN fo.glumac g " +
           "WHERE LOWER(g.ime) LIKE LOWER(CONCAT('%', :ime, '%')) " +
           "OR LOWER(g.prezime) LIKE LOWER(CONCAT('%', :ime, '%'))")
    List<Film> findByGlumac(@Param("ime") String ime);

    @Query("SELECT DISTINCT f FROM Film f " +
           "LEFT JOIN f.zanrs z " +
           "LEFT JOIN f.filmOsobas fo " +
           "LEFT JOIN fo.glumac g " +
           "WHERE (:naziv IS NULL OR LOWER(f.naziv) LIKE LOWER(CONCAT('%', :naziv, '%'))) " +
           "AND (:zanr IS NULL OR z.naziv = :zanr) " +
           "AND (:osoba IS NULL OR LOWER(g.ime) LIKE LOWER(CONCAT('%', :osoba, '%')) " +
           "     OR LOWER(g.prezime) LIKE LOWER(CONCAT('%', :osoba, '%')) " +
           "     OR LOWER(CONCAT(g.ime, ' ', g.prezime)) LIKE LOWER(CONCAT('%', :osoba, '%')))")
    List<Film> pretraga(@Param("naziv") String naziv,
                        @Param("zanr") String zanr,
                        @Param("osoba") String osoba);

    List<Film> findBySerija(byte serija);
    
    @Query("SELECT f FROM Film f WHERE f.prosecnaOcena IS NOT NULL AND f.prosecnaOcena > 0 ORDER BY f.prosecnaOcena DESC LIMIT 10")
    List<Film> top10PoOceni();
}