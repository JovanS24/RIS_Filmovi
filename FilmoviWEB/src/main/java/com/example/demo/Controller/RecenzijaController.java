package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Service.FilmService;
import com.example.demo.Service.RecenzijaService;

import jakarta.servlet.http.HttpServletRequest;
import model.Film;
import model.Korisnik;

@Controller
@RequestMapping("/film/recenzija/")
public class RecenzijaController {

    @Autowired
    RecenzijaService recenzijaService;

    @Autowired
    FilmService filmService;

    @PostMapping("dodaj")
    public String dodaj(@RequestParam Integer idFilm,
                        @RequestParam Integer ocena,
                        @RequestParam(required = false) String komentar,
                        HttpServletRequest request) {
        Korisnik k = (Korisnik) request.getSession().getAttribute("korisnik");
        if (k == null) {
            return "redirect:/";
        }
        Film film = filmService.getById(idFilm);
        if (film != null) {
            recenzijaService.dodajRecenziju(film, k, ocena, komentar);
        }
        return "redirect:/film/detalji?id=" + idFilm;
    }

    @GetMapping("obrisi")
    public String obrisi(@RequestParam Integer idRecenzija,
                         @RequestParam Integer idFilm,
                         HttpServletRequest request) {
        Korisnik k = (Korisnik) request.getSession().getAttribute("korisnik");
        if (k != null && k.getUloga().getNaziv().equals("Admin")) {
            recenzijaService.obrisiRecenziju(idRecenzija);
        }
        return "redirect:/film/detalji?id=" + idFilm;
    }
}