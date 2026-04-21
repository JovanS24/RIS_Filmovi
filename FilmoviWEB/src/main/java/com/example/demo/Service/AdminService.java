package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.GlumacRepository;
import com.example.demo.Repository.KorisnikRepository;
import com.example.demo.Repository.UlogaRepository;
import com.example.demo.Repository.ZanrRepository;

import model.Glumac;
import model.Korisnik;
import model.Uloga;
import model.Zanr;

@Service
public class AdminService {

    @Autowired
    ZanrRepository zanrRepo;

    @Autowired
    KorisnikRepository korisnikRepo;

    @Autowired
    UlogaRepository ulogaRepo;

    @Autowired
    GlumacRepository glumacRepo;

    // ===== ZANROVI =====

    public List<Zanr> getAllZanrovi() {
        return zanrRepo.findAll();
    }

    public boolean dodajZanr(String naziv, String opis) {
        if (zanrRepo.findByNaziv(naziv) != null) return false;
        Zanr z = new Zanr();
        z.setNaziv(naziv);
        z.setOpis(opis);
        zanrRepo.save(z);
        return true;
    }

    public void izmeniZanr(Integer id, String naziv, String opis) {
        Zanr z = zanrRepo.findById(id).orElse(null);
        if (z != null) {
            z.setNaziv(naziv);
            z.setOpis(opis);
            zanrRepo.save(z);
        }
    }

    public void obrisiZanr(Integer id) {
        zanrRepo.deleteById(id);
    }

    // ===== KORISNICI =====

    public List<Korisnik> getAllKorisnici() {
        return korisnikRepo.findAll();
    }

    public List<Uloga> getAllUloge() {
        return ulogaRepo.findAll();
    }

    public void promeniUlogu(Integer idKorisnik, Integer idUloga) {
        Korisnik k = korisnikRepo.findById(idKorisnik).orElse(null);
        Uloga u = ulogaRepo.findById(idUloga).orElse(null);
        if (k != null && u != null) {
            k.setUloga(u);
            korisnikRepo.save(k);
        }
    }

    public void obrisiKorisnika(Integer id) {
        korisnikRepo.deleteById(id);
    }

    // ===== GLUMCI / REDITELJI =====

    public List<Glumac> getAllGlumci() {
        return glumacRepo.findAll();
    }

    public boolean dodajOsobu(String ime, String prezime, String biografija) {
        if (glumacRepo.findByImeAndPrezime(ime, prezime) != null) return false;
        Glumac g = new Glumac();
        g.setIme(ime);
        g.setPrezime(prezime);
        g.setBiografija(biografija);
        glumacRepo.save(g);
        return true;
    }
    
    public void izmeniOsobu(Integer id, String ime, String prezime) {
        Glumac g = glumacRepo.findById(id).orElse(null);
        if (g != null) {
            g.setIme(ime);
            g.setPrezime(prezime);
            glumacRepo.save(g);
        }
    }

    public void obrisiOsobu(Integer id) {
        glumacRepo.deleteById(id);
    }
}