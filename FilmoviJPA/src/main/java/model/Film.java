package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="Film")
@NamedQuery(name="Film.findAll", query="SELECT f FROM Film f")
public class Film implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idFilm;

	private int godinaIzlaska;

	private String naziv;

	private String opis;

	private String posterUrl;

	private byte serija;

	private int trajanje;

	private Double prosecnaOcena;

	@ManyToOne
	@JoinColumn(name="idKorisnik")
	private Korisnik korisnik;

	@OneToMany(mappedBy="film")
	private List<FilmOsoba> filmOsobas;

	@ManyToMany(mappedBy="films")
	private List<Zanr> zanrs;

	@OneToMany(mappedBy="film")
	private List<ListaOmiljeniFilm> listaOmiljeniFilms;

	@OneToMany(mappedBy="film")
	private List<Recenzija> recenzijas;

	public Film() {
	}

	public int getIdFilm() {
		return this.idFilm;
	}

	public void setIdFilm(int idFilm) {
		this.idFilm = idFilm;
	}

	public int getGodinaIzlaska() {
		return this.godinaIzlaska;
	}

	public void setGodinaIzlaska(int godinaIzlaska) {
		this.godinaIzlaska = godinaIzlaska;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getOpis() {
		return this.opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public String getPosterUrl() {
		return this.posterUrl;
	}

	public void setPosterUrl(String posterUrl) {
		this.posterUrl = posterUrl;
	}

	public byte getSerija() {
		return this.serija;
	}

	public void setSerija(byte serija) {
		this.serija = serija;
	}

	public int getTrajanje() {
		return this.trajanje;
	}

	public void setTrajanje(int trajanje) {
		this.trajanje = trajanje;
	}

	public Double getProsecnaOcena() {
		return this.prosecnaOcena;
	}

	public void setProsecnaOcena(Double prosecnaOcena) {
		this.prosecnaOcena = prosecnaOcena;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

	public List<FilmOsoba> getFilmOsobas() {
		return this.filmOsobas;
	}

	public void setFilmOsobas(List<FilmOsoba> filmOsobas) {
		this.filmOsobas = filmOsobas;
	}

	public FilmOsoba addFilmOsoba(FilmOsoba filmOsoba) {
		getFilmOsobas().add(filmOsoba);
		filmOsoba.setFilm(this);
		return filmOsoba;
	}

	public FilmOsoba removeFilmOsoba(FilmOsoba filmOsoba) {
		getFilmOsobas().remove(filmOsoba);
		filmOsoba.setFilm(null);
		return filmOsoba;
	}

	public List<Zanr> getZanrs() {
		return this.zanrs;
	}

	public void setZanrs(List<Zanr> zanrs) {
		this.zanrs = zanrs;
	}

	public List<ListaOmiljeniFilm> getListaOmiljeniFilms() {
		return this.listaOmiljeniFilms;
	}

	public void setListaOmiljeniFilms(List<ListaOmiljeniFilm> listaOmiljeniFilms) {
		this.listaOmiljeniFilms = listaOmiljeniFilms;
	}

	public ListaOmiljeniFilm addListaOmiljeniFilm(ListaOmiljeniFilm listaOmiljeniFilm) {
		getListaOmiljeniFilms().add(listaOmiljeniFilm);
		listaOmiljeniFilm.setFilm(this);
		return listaOmiljeniFilm;
	}

	public ListaOmiljeniFilm removeListaOmiljeniFilm(ListaOmiljeniFilm listaOmiljeniFilm) {
		getListaOmiljeniFilms().remove(listaOmiljeniFilm);
		listaOmiljeniFilm.setFilm(null);
		return listaOmiljeniFilm;
	}

	public List<Recenzija> getRecenzijas() {
		return this.recenzijas;
	}

	public void setRecenzijas(List<Recenzija> recenzijas) {
		this.recenzijas = recenzijas;
	}

	public Recenzija addRecenzija(Recenzija recenzija) {
		getRecenzijas().add(recenzija);
		recenzija.setFilm(this);
		return recenzija;
	}

	public Recenzija removeRecenzija(Recenzija recenzija) {
		getRecenzijas().remove(recenzija);
		recenzija.setFilm(null);
		return recenzija;
	}
}