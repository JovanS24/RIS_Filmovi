package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.DTO.PretragaDTO;
import com.example.demo.Service.FilmService;
import com.example.demo.Service.RecenzijaService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import model.Film;
import model.Korisnik;

@Controller
@RequestMapping("/film/")
public class FilmController {

    @Autowired
    FilmService service;
    
    @Autowired
    RecenzijaService recenzijaService;
        
    @GetMapping("lista")
    public String lista(@RequestParam(required = false) String tip, Model m) {
        List<Film> filmovi;

        if ("film".equals(tip)) {
            filmovi = service.getByTip(false);
        } else if ("serija".equals(tip)) {
            filmovi = service.getByTip(true);
        } else {
            filmovi = service.getAll();
        }

        m.addAttribute("filmovi", filmovi);
        m.addAttribute("zanrovi", service.getAllZanrovi());
        m.addAttribute("tip", tip);
        return "glavna";
    }

    @GetMapping("pretraga")
    public String pretraga(@Valid @ModelAttribute("pretragaDTO") PretragaDTO dto,
                           BindingResult result, Model m) {
        if (result.hasErrors()) {
            m.addAttribute("filmovi", service.getAll());
            m.addAttribute("zanrovi", service.getAllZanrovi());
            m.addAttribute("errors", result.getAllErrors());
            return "glavna";
        }

        m.addAttribute("filmovi", service.pretraga(dto));
        m.addAttribute("zanrovi", service.getAllZanrovi());
        m.addAttribute("naziv", dto.getNaziv());
        m.addAttribute("zanr", dto.getZanr());
        m.addAttribute("osoba", dto.getOsoba());
        return "glavna";
    }

    @GetMapping("obrisi")
    public String obrisi(@RequestParam Integer id, HttpServletRequest request) {
        service.obrisiFilm(id);
        return "redirect:/film/lista";
    }
}