package com.example.demo.Service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.FilmRepository;
import com.example.demo.Repository.RecenzijaRepository;

import model.Film;
import model.Korisnik;
import model.Recenzija;

@Service
public class RecenzijaService {

	@Autowired
	RecenzijaRepository recenzijaRepo;
	
	@Autowired
	FilmRepository filmRepo;

	public List<Recenzija> getByFilm(int idFilm) {
		return recenzijaRepo.findByFilm(idFilm);
	}

	public boolean vecPostoji(int idKorisnik, int idFilm) {
		return recenzijaRepo.findByKorisnikAndFilm(idKorisnik, idFilm) != null;
	}

	public boolean dodajRecenziju(Film film, Korisnik korisnik, int ocena, String komentar) {
		try {
			if (vecPostoji(korisnik.getIdKorisnik(), film.getIdFilm())) {
				return false;
			}
			Recenzija r = new Recenzija();
			r.setFilm(film);
			r.setKorisnik(korisnik);
			r.setOcena(ocena);
			r.setKomentar(komentar);
			r.setDatumRecenzije(new Date());
			recenzijaRepo.save(r);
			azurirajProsek(film.getIdFilm());
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean obrisiRecenziju(int idRecenzija) {
	    Recenzija r = recenzijaRepo.findById(idRecenzija).orElse(null);
	    if (r == null) return false;

	    int idFilm = r.getFilm().getIdFilm();
	    recenzijaRepo.deleteById(idRecenzija);

	    azurirajProsek(idFilm);
	    return true;
	}

	private void azurirajProsek(int idFilm) {
		Film film = filmRepo.findById(idFilm).orElse(null);
		if (film != null) {
			Double prosek = recenzijaRepo.prosecnaOcena(idFilm);
			film.setProsecnaOcena(prosek);
			filmRepo.save(film);
		}
	}
}