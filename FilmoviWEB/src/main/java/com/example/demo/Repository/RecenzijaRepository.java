package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import model.Recenzija;

public interface RecenzijaRepository extends JpaRepository<Recenzija, Integer> {

    @Query("SELECT r FROM Recenzija r WHERE r.film.idFilm = :idFilm")
    List<Recenzija> findByFilm(@Param("idFilm") int idFilm);

    @Query("SELECT r FROM Recenzija r WHERE r.korisnik.idKorisnik = :idKorisnik AND r.film.idFilm = :idFilm")
    Recenzija findByKorisnikAndFilm(@Param("idKorisnik") int idKorisnik, @Param("idFilm") int idFilm);

    @Query("SELECT AVG(r.ocena) FROM Recenzija r WHERE r.film.idFilm = :idFilm")
    Double prosecnaOcena(@Param("idFilm") int idFilm);

}