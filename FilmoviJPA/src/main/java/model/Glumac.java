package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;


/**
 * The persistent class for the Glumac database table.
 * 
 */
@Entity
@NamedQuery(name="Glumac.findAll", query="SELECT g FROM Glumac g")
public class Glumac implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idGlumac;

	private String biografija;

	private String ime;

	private String prezime;

	//bi-directional many-to-one association to FilmOsoba
	@OneToMany(mappedBy="glumac")
	private List<FilmOsoba> filmOsobas;

	public Glumac() {
	}

	public int getIdGlumac() {
		return this.idGlumac;
	}

	public void setIdGlumac(int idGlumac) {
		this.idGlumac = idGlumac;
	}

	public String getBiografija() {
		return this.biografija;
	}

	public void setBiografija(String biografija) {
		this.biografija = biografija;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return this.prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public List<FilmOsoba> getFilmOsobas() {
		return this.filmOsobas;
	}

	public void setFilmOsobas(List<FilmOsoba> filmOsobas) {
		this.filmOsobas = filmOsobas;
	}

	public FilmOsoba addFilmOsoba(FilmOsoba filmOsoba) {
		getFilmOsobas().add(filmOsoba);
		filmOsoba.setGlumac(this);

		return filmOsoba;
	}

	public FilmOsoba removeFilmOsoba(FilmOsoba filmOsoba) {
		getFilmOsobas().remove(filmOsoba);
		filmOsoba.setGlumac(null);

		return filmOsoba;
	}

}