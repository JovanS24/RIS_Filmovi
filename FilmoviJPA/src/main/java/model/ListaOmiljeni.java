package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the ListaOmiljeni database table.
 * 
 */
@Entity
@NamedQuery(name="ListaOmiljeni.findAll", query="SELECT l FROM ListaOmiljeni l")
public class ListaOmiljeni implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int idLista;

	private String naziv;

	//bi-directional many-to-one association to Korisnik
	@ManyToOne
@JoinColumn(name="idKorisnik")
	private Korisnik korisnik;

	//bi-directional many-to-one association to ListaOmiljeniFilm
	@OneToMany(mappedBy="listaOmiljeni")
	private List<ListaOmiljeniFilm> listaOmiljeniFilms;

	public ListaOmiljeni() {
	}

	public int getIdLista() {
		return this.idLista;
	}

	public void setIdLista(int idLista) {
		this.idLista = idLista;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public Korisnik getKorisnik() {
		return this.korisnik;
	}

	public void setKorisnik(Korisnik korisnik) {
		this.korisnik = korisnik;
	}

	public List<ListaOmiljeniFilm> getListaOmiljeniFilms() {
		return this.listaOmiljeniFilms;
	}

	public void setListaOmiljeniFilms(List<ListaOmiljeniFilm> listaOmiljeniFilms) {
		this.listaOmiljeniFilms = listaOmiljeniFilms;
	}

	public ListaOmiljeniFilm addListaOmiljeniFilm(ListaOmiljeniFilm listaOmiljeniFilm) {
		getListaOmiljeniFilms().add(listaOmiljeniFilm);
		listaOmiljeniFilm.setListaOmiljeni(this);

		return listaOmiljeniFilm;
	}

	public ListaOmiljeniFilm removeListaOmiljeniFilm(ListaOmiljeniFilm listaOmiljeniFilm) {
		getListaOmiljeniFilms().remove(listaOmiljeniFilm);
		listaOmiljeniFilm.setListaOmiljeni(null);

		return listaOmiljeniFilm;
	}

}