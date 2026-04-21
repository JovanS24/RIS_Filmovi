package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.DTO.FilmDTO;
import com.example.demo.Service.FilmService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import model.Film;
import model.Korisnik;

@Controller
@RequestMapping("/film/")
public class DodajFilmController {

    @Autowired
    FilmService service;

    private boolean imaPrivilegiju(HttpServletRequest request) {
        Korisnik k = (Korisnik) request.getSession().getAttribute("korisnik");
        return k != null && (k.getUloga().getNaziv().equals("Admin") || k.getUloga().getNaziv().equals("Moderator"));
    }

    @GetMapping("dodaj")
    public String dodajForma(HttpServletRequest request, Model m) {
        if (!imaPrivilegiju(request)) return "redirect:/film/lista";
        m.addAttribute("zanrovi", service.getAllZanrovi());
        m.addAttribute("glumci", service.getAllGlumci());
        return "dodajFilm";
    }

    @PostMapping("sacuvaj")
    public String sacuvaj(@Valid @ModelAttribute("filmDTO") FilmDTO dto,
                          BindingResult result,
                          @RequestParam(required = false) MultipartFile poster,
                          HttpServletRequest request,
                          Model m) {
        if (!imaPrivilegiju(request)) return "redirect:/film/lista";

        if (result.hasErrors()) {
            m.addAttribute("errors", result.getAllErrors());
            m.addAttribute("zanrovi", service.getAllZanrovi());
            m.addAttribute("glumci", service.getAllGlumci());
            return "dodajFilm";
        }

        Korisnik k = (Korisnik) request.getSession().getAttribute("korisnik");
        String uploadPath = request.getServletContext().getRealPath("/uploads/");
        service.dodajFilm(dto, poster, k, uploadPath);
        return "redirect:/film/lista";
    }

    @GetMapping("izmeni")
    public String izmeniForma(@RequestParam Integer id, HttpServletRequest request, Model m) {
        if (!imaPrivilegiju(request)) return "redirect:/film/lista";
        Film film = service.getById(id);
        if (film == null) return "redirect:/film/lista";
        m.addAttribute("film", film);
        m.addAttribute("zanrovi", service.getAllZanrovi());
        m.addAttribute("glumci", service.getAllGlumci());
        return "editFilm";
    }

    @PostMapping("azuriraj")
    public String azuriraj(@RequestParam Integer idFilm,
                           @RequestParam String naziv,
                           @RequestParam(required = false) String opis,
                           @RequestParam Integer godinaIzlaska,
                           @RequestParam Integer trajanje,
                           boolean serija,
                           @RequestParam(required = false) MultipartFile poster,
                           @RequestParam(required = false) List<Integer> zanrIds,
                           @RequestParam(required = false) List<Integer> reziserIds,
                           @RequestParam(required = false) List<Integer> glumacIds,
                           @RequestParam(required = false) List<String> imeUloga,
                           HttpServletRequest request) {
        if (!imaPrivilegiju(request)) return "redirect:/film/lista";

        String uploadPath = request.getServletContext().getRealPath("/uploads/");
        service.izmeniFilm(idFilm, naziv, opis, godinaIzlaska, trajanje, serija,
                          poster, uploadPath, zanrIds, reziserIds, glumacIds, imeUloga);
        return "redirect:/film/detalji?id=" + idFilm;
    }
}