package com.example.demo.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.DTO.FilmDTO;
import com.example.demo.DTO.PretragaDTO;
import com.example.demo.Exception.FilmNotFound;
import com.example.demo.Repository.FilmOsobaRepository;
import com.example.demo.Repository.FilmRepository;
import com.example.demo.Repository.GlumacRepository;
import com.example.demo.Repository.ZanrRepository;

import model.Film;
import model.FilmOsoba;
import model.Glumac;
import model.Korisnik;
import model.Zanr;

@Service
public class FilmService {

    @Autowired
    FilmRepository filmRepo;

    @Autowired
    ZanrRepository zanrRepo;

    @Autowired
    GlumacRepository glumacRepo;

    @Autowired
    FilmOsobaRepository filmOsobaRepo;

    public List<Film> getAll() {
        return filmRepo.findAll();
    }

    public Film getById(Integer id) {
        Film f = filmRepo.findById(id).orElse(null);
        
        if(f == null) {
        	throw new FilmNotFound("Film nije pronadjen",id);
        }
        return f;
    }

    public List<Film> pretraga(PretragaDTO dto) {
        if (dto.isEmpty()) return filmRepo.findAll();
        return filmRepo.pretraga(dto.getNaziv(), dto.getZanr(), dto.getOsoba());
    }

    public List<Film> getByTip(boolean serija) {
        return filmRepo.findBySerija(serija ? (byte) 1 : (byte) 0);
    }

    public List<Zanr> getAllZanrovi() {
        return zanrRepo.findAll();
    }

    public List<Glumac> getAllGlumci() {
        return glumacRepo.findAll();
    }

    public boolean dodajFilm(FilmDTO dto, MultipartFile poster, Korisnik korisnik, String uploadPath) {
        try {
            Film film = new Film();
            film.setNaziv(dto.getNaziv());
            film.setOpis(dto.getOpis());
            film.setGodinaIzlaska(dto.getGodinaIzlaska());
            film.setTrajanje(dto.getTrajanje());
            film.setSerija(dto.isSerija() ? (byte) 1 : (byte) 0);
            film.setKorisnik(korisnik);

            if (poster != null && !poster.isEmpty()) {
                film.setPosterUrl("uploads/" + sacuvajPoster(poster, uploadPath));
            }

            Film saved = filmRepo.save(film);
            dodajZanrove(saved, dto.getZanrIds());
            dodajOsobe(saved, dto.getReziserIds(), dto.getGlumacIds(), dto.getImeUloga());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean izmeniFilm(Integer idFilm, String naziv, String opis,
                              Integer godinaIzlaska, Integer trajanje, boolean serija,
                              MultipartFile poster, String uploadPath,
                              List<Integer> zanrIds, List<Integer> reziserIds,
                              List<Integer> glumacIds, List<String> imeUloga) {
        try {
            Film film = filmRepo.findById(idFilm).orElse(null);
            if (film == null) return false;

            film.setNaziv(naziv);
            film.setOpis(opis);
            film.setGodinaIzlaska(godinaIzlaska);
            film.setTrajanje(trajanje);
            film.setSerija(serija ? (byte) 1 : (byte) 0);

            if (poster != null && !poster.isEmpty()) {
                film.setPosterUrl("uploads/" + sacuvajPoster(poster, uploadPath));
            }

            filmRepo.save(film);

            List<Zanr> stariZanrovi = zanrRepo.findAll();
            for (Zanr z : stariZanrovi) {
                z.getFilms().remove(film);
            }
            zanrRepo.saveAll(stariZanrovi);   

            dodajZanrove(film, zanrIds);

            filmOsobaRepo.deleteByFilm(idFilm);
            dodajOsobe(film, reziserIds, glumacIds, imeUloga);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean obrisiFilm(Integer id) {
        try {
            filmRepo.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void dodajZanrove(Film film, List<Integer> zanrIds) {
        if (zanrIds != null) {
            List<Zanr> zanrovi = zanrRepo.findAllById(zanrIds);
            for (Zanr z : zanrovi) {
                z.getFilms().add(film);
            }
            zanrRepo.saveAll(zanrovi);
        }
    }

    private void dodajOsobe(Film film, List<Integer> reziserIds, List<Integer> glumacIds, List<String> imeUloga) {
        if (reziserIds != null) {
            for (Integer reziserId : reziserIds) {
                Glumac reziser = glumacRepo.findById(reziserId).orElse(null);
                if (reziser != null) {
                    FilmOsoba fo = new FilmOsoba();
                    fo.setFilm(film);
                    fo.setGlumac(reziser);
                    fo.setReziser((byte) 1);
                    fo.setRedosled(0);
                    filmOsobaRepo.save(fo);
                }
            }
        }

        if (glumacIds != null) {
            for (int i = 0; i < glumacIds.size(); i++) {
                Integer glumacId = glumacIds.get(i);
                if (reziserIds != null && reziserIds.contains(glumacId)) continue;
                Glumac glumac = glumacRepo.findById(glumacId).orElse(null);
                if (glumac != null) {
                    FilmOsoba fo = new FilmOsoba();
                    fo.setFilm(film);
                    fo.setGlumac(glumac);
                    fo.setReziser((byte) 0);
                    fo.setImeUloge(imeUloga != null && i < imeUloga.size() ? imeUloga.get(i) : null);
                    fo.setRedosled(i + 1);
                    filmOsobaRepo.save(fo);
                }
            }
        }
    }

    private String sacuvajPoster(MultipartFile poster, String uploadPath) throws Exception {
        String fileName = UUID.randomUUID() + "_" + poster.getOriginalFilename();
        Path path = Paths.get(uploadPath);
        if (!Files.exists(path)) Files.createDirectories(path);
        Files.copy(poster.getInputStream(), path.resolve(fileName));
        return fileName;
    }
}