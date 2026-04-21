package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.KoristnikDTO;
import com.example.demo.Repository.KorisnikRepository;
import com.example.demo.Repository.UlogaRepository;

import model.Korisnik;
import model.Uloga;

@Service
public class loginService {

	@Autowired
	KorisnikRepository korisnikRepo;

	@Autowired
	UlogaRepository ulogaRepo;
	@Autowired
	PasswordEncoder passwordEncoder;

	public Korisnik findByUsername(String username) {
		return korisnikRepo.findByUsername(username);
	}

	public boolean dodajKorisnika(KoristnikDTO dto) {
		try {
			Korisnik k = new Korisnik();
			k.setUsername(dto.getUsername());
			k.setLozinka(passwordEncoder.encode(dto.getLozinka()));
			k.setEmail(dto.getEmail());
			k.setIme(dto.getIme());
			k.setPrezime(dto.getPrezime());

			Uloga u = ulogaRepo.findById(3).orElse(null);
			if (u == null)
				return false;

			k.setUloga(u);
			korisnikRepo.save(k);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	public Korisnik findByEmail(String email) {
	    return korisnikRepo.findByEmail(email);
	}
}