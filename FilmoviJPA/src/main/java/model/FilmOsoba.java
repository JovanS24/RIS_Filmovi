package model;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the FilmOsoba database table.
 * 
 */
@Entity
@NamedQuery(name="FilmOsoba.findAll", query="SELECT f FROM FilmOsoba f")
public class FilmOsoba implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idFilmOsoba;

	private String imeUloge;

	private int redosled;

	private byte reziser;

	//bi-directional many-to-one association to model
	@ManyToOne
@JoinColumn(name="idFilm")
	private Film film;

	//bi-directional many-to-one association to Glumac
	@ManyToOne
@JoinColumn(name="idGlumac")
	private Glumac glumac;

	public FilmOsoba() {
	}

	public int getIdFilmOsoba() {
		return this.idFilmOsoba;
	}

	public void setIdFilmOsoba(int idFilmOsoba) {
		this.idFilmOsoba = idFilmOsoba;
	}

	public String getImeUloge() {
		return this.imeUloge;
	}

	public void setImeUloge(String imeUloge) {
		this.imeUloge = imeUloge;
	}

	public int getRedosled() {
		return this.redosled;
	}

	public void setRedosled(int redosled) {
		this.redosled = redosled;
	}

	public byte getReziser() {
		return this.reziser;
	}

	public void setReziser(byte reziser) {
		this.reziser = reziser;
	}

	public Film getFilm() {
		return this.film;
	}

	public void setFilm(Film film) {
		this.film = film;
	}

	public Glumac getGlumac() {
		return this.glumac;
	}

	public void setGlumac(Glumac glumac) {
		this.glumac = glumac;
	}

}