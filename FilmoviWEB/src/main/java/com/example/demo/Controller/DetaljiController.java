package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Exception.FilmNotFound;
import com.example.demo.Service.FilmService;
import com.example.demo.Service.RecenzijaService;

import jakarta.servlet.http.HttpServletRequest;
import model.Film;
import model.Korisnik;

@Controller
@RequestMapping("/film/")
public class DetaljiController {

    @Autowired
    FilmService filmService;

    @Autowired
    RecenzijaService recenzijaService;

    @GetMapping("detalji")
    public String detalji(@RequestParam Integer id, Model m, HttpServletRequest request) {
        try {
            Film film = filmService.getById(id);
            m.addAttribute("film", film);
            m.addAttribute("recenzije", recenzijaService.getByFilm(id));
            
            Korisnik k = (Korisnik) request.getSession().getAttribute("korisnik");
            if (k != null) {
                m.addAttribute("vecOcenio", recenzijaService.vecPostoji(k.getIdKorisnik(), id));
            }
            
            return "detalji";
        } catch (FilmNotFound e) {
            System.out.println(e.getMessage());
            return "redirect:/film/lista";
        }
    }
}