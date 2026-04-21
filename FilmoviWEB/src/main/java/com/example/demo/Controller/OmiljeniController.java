package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Service.FilmService;
import com.example.demo.Service.OmiljeniService;

import jakarta.servlet.http.HttpServletRequest;
import model.Korisnik;
import model.ListaOmiljeni;

@Controller
@RequestMapping("/lista/")
public class OmiljeniController {

    @Autowired
    OmiljeniService service;

    @Autowired
    FilmService filmService;

    private Korisnik getKorisnik(HttpServletRequest request) {
        return (Korisnik) request.getSession().getAttribute("korisnik");
    }

    @GetMapping("moje")
    public String mojeListe(HttpServletRequest request, Model m) {
        Korisnik k = getKorisnik(request);
        if (k == null) return "redirect:/";
        m.addAttribute("liste", service.getByKorisnik(k.getIdKorisnik()));
        return "mojeListe";
    }

    @PostMapping("kreiraj")
    public String kreiraj(@RequestParam String naziv, HttpServletRequest request) {
        Korisnik k = getKorisnik(request);
        if (k == null) return "redirect:/";
        service.kreirajListu(naziv, k);
        return "redirect:/lista/moje";
    }

    @GetMapping("obrisi")
    public String obrisi(@RequestParam Integer id, HttpServletRequest request) {
        Korisnik k = getKorisnik(request);
        if (k == null) return "redirect:/";
        ListaOmiljeni lista = service.getById(id);
        if (lista != null && lista.getKorisnik().getIdKorisnik() == k.getIdKorisnik()) {
            service.obrisiListu(id);
        }
        return "redirect:/lista/moje";
    }

    @GetMapping("detalji")
    public String detalji(@RequestParam Integer id, HttpServletRequest request, Model m) {
        Korisnik k = getKorisnik(request);
        if (k == null) return "redirect:/";
        ListaOmiljeni lista = service.getById(id);
        if (lista == null || lista.getKorisnik().getIdKorisnik() != k.getIdKorisnik()) {
            return "redirect:/lista/moje";
        }
        m.addAttribute("lista", lista);
        m.addAttribute("filmovi", service.getFilmoviIzListe(id));
        m.addAttribute("sviFilmovi", filmService.getAll());
        return "detaljiListe";
    }

    @PostMapping("dodajFilm")
    public String dodajFilm(@RequestParam Integer idLista,
                            @RequestParam Integer idFilm,
                            HttpServletRequest request) {
        Korisnik k = getKorisnik(request);
        if (k == null) return "redirect:/";
        ListaOmiljeni lista = service.getById(idLista);
        if (lista == null || lista.getKorisnik().getIdKorisnik() != k.getIdKorisnik()) {
            return "redirect:/lista/moje";
        }
        service.dodajFilmUListu(idLista, idFilm);
        return "redirect:/lista/detalji?id=" + idLista;
    }

    @GetMapping("obrisiFilm")
    public String obrisiFilm(@RequestParam Integer idLista,
                             @RequestParam Integer idFilm,
                             HttpServletRequest request) {
        Korisnik k = getKorisnik(request);
        if (k == null) return "redirect:/";
        service.obrisiFilmIzListe(idLista, idFilm);
        return "redirect:/lista/detalji?id=" + idLista;
    }
}