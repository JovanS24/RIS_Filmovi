package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.KorisnikRepository;

import model.Korisnik;

@Service
public class MyDetailUserService implements UserDetailsService{

	@Autowired
	KorisnikRepository userrep;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Korisnik u = userrep.findByUsername(username);
	    if (u == null) {
	        throw new UsernameNotFoundException("Korisnik sa korisničkim imenom " + username + " nije pronađen.");
	    }
	    System.out.println("Nasli smo korisnika za korisnicko ime u MyDetailUserService klasi..");
		UserDetails ud = new CustomUserDetail(u);
		return ud;
	}
}