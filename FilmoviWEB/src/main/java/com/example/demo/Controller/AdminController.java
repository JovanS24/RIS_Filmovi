package com.example.demo.Controller;

import java.io.OutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Service.AdminService;
import com.example.demo.Service.FilmService;
import com.example.demo.Service.ReportService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Korisnik;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;

@Controller
@RequestMapping("/admin/")
public class AdminController {

    @Autowired
    AdminService service;

    @Autowired
    ReportService reportService;

    @Autowired
    FilmService filmService;


    @GetMapping("panel")
    public String panel(HttpServletRequest request, Model m) {
        m.addAttribute("zanrovi", service.getAllZanrovi());
        m.addAttribute("korisnici", service.getAllKorisnici());
        m.addAttribute("uloge", service.getAllUloge());
        m.addAttribute("glumci", service.getAllGlumci());
        m.addAttribute("filmovi", filmService.getAll());
        return "admin";
    }

    // ZANROVI

    @PostMapping("zanr/dodaj")
    public String dodajZanr(@RequestParam String naziv,
                            @RequestParam(required = false) String opis,
                            HttpServletRequest request) {
        if (!service.dodajZanr(naziv, opis)) {
            request.getSession().setAttribute("poruka", "Žanr '" + naziv + "' već postoji!");
        } else {
            request.getSession().setAttribute("poruka1", "Žanr '" + naziv + "' uspešno dodat!");
        }
        return "redirect:/admin/panel";
    }

    @GetMapping("zanr/obrisi")
    public String obrisiZanr(@RequestParam Integer id, HttpServletRequest request) {
        service.obrisiZanr(id);
        return "redirect:/admin/panel";
    }

    @PostMapping("zanr/izmeni")
    public String izmeniZanr(@RequestParam Integer id,
                             @RequestParam String naziv,
                             @RequestParam(required = false) String opis,
                             HttpServletRequest request) {
        service.izmeniZanr(id, naziv, opis);
        return "redirect:/admin/panel";
    }

    // KORISNICI

    @PostMapping("korisnik/uloga")
    public String promeniUlogu(@RequestParam Integer idKorisnik,
                               @RequestParam Integer idUloga,
                               HttpServletRequest request) {
        service.promeniUlogu(idKorisnik, idUloga);
        return "redirect:/admin/panel";
    }

    @GetMapping("korisnik/obrisi")
    public String obrisiKorisnika(@RequestParam Integer id, HttpServletRequest request) {
        Korisnik admin = (Korisnik) request.getSession().getAttribute("korisnik");
        if (admin.getIdKorisnik() == id) return "redirect:/admin/panel";
        service.obrisiKorisnika(id);
        return "redirect:/admin/panel";
    }

    // GLUMCI/REDITELJI

    @PostMapping("osoba/dodaj")
    public String dodajOsobu(@RequestParam String ime,
                             @RequestParam String prezime,
                             @RequestParam(required = false) String biografija,
                             HttpServletRequest request) {
        if (!service.dodajOsobu(ime, prezime, biografija)) {
            request.getSession().setAttribute("poruka2", ime + " " + prezime + " već postoji!");
        } else {
            request.getSession().setAttribute("poruka3", ime + " " + prezime + " uspešno dodat!");
        }
        return "redirect:/admin/panel";
    }

    @PostMapping("osoba/izmeni")
    public String izmeniOsobu(@RequestParam Integer id,
                              @RequestParam String ime,
                              @RequestParam String prezime,
                              HttpServletRequest request) {
        service.izmeniOsobu(id, ime, prezime);
        return "redirect:/admin/panel";
    }

    @GetMapping("osoba/obrisi")
    public String obrisiOsobu(@RequestParam Integer id, HttpServletRequest request) {
        service.obrisiOsobu(id);
        return "redirect:/admin/panel";
    }

    // IZVESTAJI

    @GetMapping("izvestaj/filmovi")
    public void izvestajFilmovi(HttpServletRequest request, HttpServletResponse response) {
        try {
            JasperPrint jasperPrint = reportService.listaFilmova();
            response.setContentType("application/x-download");
            response.addHeader("Content-disposition", "attachment; filename=listaFilmova.pdf");
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @PostMapping("izvestaj/recenzije")
    public void izvestajRecenzije(@RequestParam("film") Integer idFilm,
                                  HttpServletResponse response) {
        try {
            JasperPrint jasperPrint = reportService.recenzijeZaFilm(idFilm);
            response.setContentType("application/x-download");
            response.addHeader("Content-disposition", "attachment; filename=recenzijeZaFilm " + filmService.getById(idFilm).getNaziv() +".pdf");
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @GetMapping("izvestaj/top10")
    public void izvestajTop10(HttpServletRequest request, HttpServletResponse response) {
        try {
            JasperPrint jasperPrint = reportService.top10Filmova();
            response.setContentType("application/x-download");
            response.addHeader("Content-disposition", "attachment; filename=top10Filmova.pdf");
            OutputStream out = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint, out);
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}