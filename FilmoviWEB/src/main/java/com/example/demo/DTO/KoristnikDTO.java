package com.example.demo.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class KoristnikDTO {
	@NotBlank(message = "Korisničko ime ne sme biti prazno.")
	@Size(min = 3, max = 50, message = "Korisničko ime mora imati 3-50 karaktera.")
	private String username;

	@NotBlank(message = "Lozinka ne sme biti prazna.")
	@Size(min = 4, max = 100, message = "Lozinka mora imati najmanje 4 karaktera.")
	private String lozinka;

	@NotBlank(message = "Email ne sme biti prazan.")
	@Email(message = "Email nije validan.")
	private String email;

	@NotBlank(message = "Ime ne sme biti prazno.")
	@Size(max = 50, message = "Ime ne sme biti duže od 50 karaktera.")
	private String ime;

	@NotBlank(message = "Prezime ne sme biti prazno.")
	@Size(max = 50, message = "Prezime ne sme biti duže od 50 karaktera.")
	private String prezime;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getLozinka() {
		return lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}
}
