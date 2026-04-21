package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import model.ListaOmiljeniFilm;
import model.ListaOmiljeniFilmPK;

public interface OmiljeniFilmRepository extends JpaRepository<ListaOmiljeniFilm, ListaOmiljeniFilmPK> {

    @Query("SELECT lf FROM ListaOmiljeniFilm lf WHERE lf.listaOmiljeni.idLista = :idLista")
    List<ListaOmiljeniFilm> findByLista(@Param("idLista") int idLista);

    @Modifying
    @Transactional
    @Query("DELETE FROM ListaOmiljeniFilm lf WHERE lf.listaOmiljeni.idLista = :idLista AND lf.film.idFilm = :idFilm")
    void obrisiIzListe(@Param("idLista") int idLista, @Param("idFilm") int idFilm);
}