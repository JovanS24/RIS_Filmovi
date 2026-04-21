package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the Recenzija database table.
 * 
 */
@Entity
@NamedQuery(name="Recenzija.findAll", query="SELECT r FROM Recenzija r")
public class Recenzija implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idRecenzija;

	@Temporal(TemporalType.DATE)
	private Date datumRecenzije;

	private String komentar;

	private int ocena;

	//bi-directional many-to-one association to model
	@ManyToOne
@JoinColumn(name="idFilm")
	private Film film;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
@JoinColumn(name="idKorisnik")
	private Korisnik korisnik;

	public Recenzija() {
	}

	public int getIdRecenzija() {
		return this.idRecenzija;
	}

	public void setIdRecenzija(int idRecenzija) {
		this.idRecenzija = idRecenzija;
	}

	public Date getDatumRecenzije() {
		return this.datumRecenzije;
	}

	public void setDatumRecenzije(Date datumRecenzije) {
		this.datumRecenzije = datumRecenzije;
	}

	public String getKomentar() {
		return this.komentar;
	}

	public void setKomentar(String komentar) {
		this.komentar = komentar;
	}

	public int getOcena() {
		return this.ocena;
	}

	public void setOcena(int ocena) {
		this.ocena = ocena;
	}

	public Film getFilm() {
		return this.film;
	}

	public void setFilm(Film film) {
		this.film = film;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

}