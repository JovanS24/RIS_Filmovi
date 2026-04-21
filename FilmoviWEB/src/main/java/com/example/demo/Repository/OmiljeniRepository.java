package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import model.ListaOmiljeni;

public interface OmiljeniRepository extends JpaRepository<ListaOmiljeni, Integer> {

    @Query("SELECT l FROM ListaOmiljeni l WHERE l.korisnik.idKorisnik = :idKorisnik")
    List<ListaOmiljeni> findByKorisnik(@Param("idKorisnik") int idKorisnik);
}