package com.example.demo.Service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.FilmRepository;
import com.example.demo.Repository.OmiljeniFilmRepository;
import com.example.demo.Repository.OmiljeniRepository;

import model.Film;
import model.Korisnik;
import model.ListaOmiljeni;
import model.ListaOmiljeniFilm;
import model.ListaOmiljeniFilmPK;

@Service
public class OmiljeniService {

    @Autowired
    OmiljeniRepository omiljeniRepo;

    @Autowired
    OmiljeniFilmRepository omiljeniFilmRepo;

    @Autowired
    FilmRepository filmRepo;

    public List<ListaOmiljeni> getByKorisnik(int idKorisnik) {
        return omiljeniRepo.findByKorisnik(idKorisnik);
    }

    public ListaOmiljeni getById(int idLista) {
        return omiljeniRepo.findById(idLista).orElse(null);
    }

    public void kreirajListu(String naziv, Korisnik korisnik) {
        ListaOmiljeni l = new ListaOmiljeni();
        l.setNaziv(naziv);
        l.setKorisnik(korisnik);
        omiljeniRepo.save(l);
    }

    public void obrisiListu(int idLista) {
    	omiljeniRepo.deleteById(idLista);
    }

    public List<ListaOmiljeniFilm> getFilmoviIzListe(int idLista) {
        return omiljeniFilmRepo.findByLista(idLista);
    }

    public boolean dodajFilmUListu(int idLista, int idFilm) {
        try {
            ListaOmiljeni lista = omiljeniRepo.findById(idLista).orElse(null);
            Film film = filmRepo.findById(idFilm).orElse(null);
            if (lista == null || film == null) return false;

            ListaOmiljeniFilmPK pk = new ListaOmiljeniFilmPK();
            pk.setIdLista(idLista);
            pk.setIdFilm(idFilm);

            if (omiljeniFilmRepo.existsById(pk)) return false;

            ListaOmiljeniFilm lf = new ListaOmiljeniFilm();
            lf.setId(pk);
            lf.setListaOmiljeni(lista);
            lf.setFilm(film);
            lf.setDatumDodavanja(new Date());
            omiljeniFilmRepo.save(lf);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void obrisiFilmIzListe(int idLista, int idFilm) {
        omiljeniFilmRepo.obrisiIzListe(idLista, idFilm);
    }
}