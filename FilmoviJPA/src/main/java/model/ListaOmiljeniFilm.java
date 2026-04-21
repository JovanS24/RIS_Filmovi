package model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.Date;


/**
 * The persistent class for the ListaOmiljeniFilm database table.
 * 
 */
@Entity
@NamedQuery(name="ListaOmiljeniFilm.findAll", query="SELECT l FROM ListaOmiljeniFilm l")
public class ListaOmiljeniFilm implements Serializable {
	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private ListaOmiljeniFilmPK id;

	@Temporal(TemporalType.DATE)
	private Date datumDodavanja;

	//bi-directional many-to-one association to model
	@ManyToOne
@JoinColumn(name="idFilm",insertable=false, updatable=false)
	private Film film;

	//bi-directional many-to-one association to ListaOmiljeni
	@ManyToOne
@JoinColumn(name="idLista",insertable=false, updatable=false)
	private ListaOmiljeni listaOmiljeni;

	public ListaOmiljeniFilm() {
	}

	public ListaOmiljeniFilmPK getId() {
		return this.id;
	}

	public void setId(ListaOmiljeniFilmPK id) {
		this.id = id;
	}

	public Date getDatumDodavanja() {
		return this.datumDodavanja;
	}

	public void setDatumDodavanja(Date datumDodavanja) {
		this.datumDodavanja = datumDodavanja;
	}

	public Film getFilm() {
		return this.film;
	}

	public void setFilm(Film film) {
		this.film = film;
	}

	public ListaOmiljeni getListaOmiljeni() {
		return this.listaOmiljeni;
	}

	public void setListaOmiljeni(ListaOmiljeni listaOmiljeni) {
		this.listaOmiljeni = listaOmiljeni;
	}

}