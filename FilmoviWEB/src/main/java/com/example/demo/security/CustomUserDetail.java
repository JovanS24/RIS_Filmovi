package com.example.demo.security;

import java.util.ArrayList;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import model.Korisnik;

public class CustomUserDetail implements UserDetails{

	private Korisnik kor;

	public Korisnik getKorisnik() {
		return kor;
	}
	public void setKorisnik(Korisnik k) {
		this.kor = k;
	}
	public CustomUserDetail(Korisnik k) {
		this.kor = k;
	}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		Collection<SimpleGrantedAuthority> authorities = new ArrayList<SimpleGrantedAuthority>();
		System.out.println("Uloga korisnika: "+kor.getUloga().getNaziv());
		authorities.add(new SimpleGrantedAuthority("ROLE_" + kor.getUloga().getNaziv().toUpperCase()));
		return authorities;
	}
	@Override
	public String getPassword() {
		return kor.getLozinka();
	}
	@Override
	public String getUsername() {
		return kor.getUsername();
	}
	@Override
	public boolean isEnabled() {
		return true;
	}
	@Override
	public boolean isAccountNonExpired() {
		return true;
	}
	@Override
	public boolean isAccountNonLocked() {
		return true;
	}
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}
}