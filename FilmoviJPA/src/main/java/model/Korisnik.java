package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the Korisnik database table.
 * 
 */
@Entity
@NamedQuery(name="Korisnik.findAll", query="SELECT k FROM Korisnik k")
public class Korisnik implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idKorisnik;

	@Temporal(TemporalType.DATE)
	private Date datumRegistracije;

	private String email;

	private String ime;

	private String lozinka;

	private String prezime;

	private String username;

	//bi-directional many-to-one association to model
	@OneToMany(mappedBy="korisnik")
	private List<Film> films;

	//bi-directional many-to-one association to Uloga
	@ManyToOne
@JoinColumn(name="idUloga")
	private Uloga uloga;

	//bi-directional many-to-one association to ListaOmiljeni
	@OneToMany(mappedBy="korisnik")
	private List<ListaOmiljeni> listaOmiljenis;

	//bi-directional many-to-one association to Recenzija
	@OneToMany(mappedBy="korisnik")
	private List<Recenzija> recenzijas;

	public Korisnik() {
	}

	public int getIdKorisnik() {
		return this.idKorisnik;
	}

	public void setIdKorisnik(int idKorisnik) {
		this.idKorisnik = idKorisnik;
	}

	public Date getDatumRegistracije() {
		return this.datumRegistracije;
	}

	public void setDatumRegistracije(Date datumRegistracije) {
		this.datumRegistracije = datumRegistracije;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getLozinka() {
		return this.lozinka;
	}

	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}

	public String getPrezime() {
		return this.prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getUsername() {
		return this.username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public List<Film> getFilms() {
		return this.films;
	}

	public void setFilms(List<Film> films) {
		this.films = films;
	}

	public Film addFilm(Film film) {
		getFilms().add(film);
		film.setKorisnik(this);

		return film;
	}

	public Film removeFilm(Film film) {
		getFilms().remove(film);
		film.setKorisnik(null);

		return film;
	}

	public Uloga getUloga() {
		return this.uloga;
	}

	public void setUloga(Uloga uloga) {
		this.uloga = uloga;
	}

	public List<ListaOmiljeni> getListaOmiljenis() {
		return this.listaOmiljenis;
	}

	public void setListaOmiljenis(List<ListaOmiljeni> listaOmiljenis) {
		this.listaOmiljenis = listaOmiljenis;
	}

	public ListaOmiljeni addListaOmiljeni(ListaOmiljeni listaOmiljeni) {
		getListaOmiljenis().add(listaOmiljeni);
		listaOmiljeni.setKorisnik(this);

		return listaOmiljeni;
	}

	public ListaOmiljeni removeListaOmiljeni(ListaOmiljeni listaOmiljeni) {
		getListaOmiljenis().remove(listaOmiljeni);
		listaOmiljeni.setKorisnik(null);

		return listaOmiljeni;
	}

	public List<Recenzija> getRecenzijas() {
		return this.recenzijas;
	}

	public void setRecenzijas(List<Recenzija> recenzijas) {
		this.recenzijas = recenzijas;
	}

	public Recenzija addRecenzija(Recenzija recenzija) {
		getRecenzijas().add(recenzija);
		recenzija.setKorisnik(this);

		return recenzija;
	}

	public Recenzija removeRecenzija(Recenzija recenzija) {
		getRecenzijas().remove(recenzija);
		recenzija.setKorisnik(null);

		return recenzija;
	}

}