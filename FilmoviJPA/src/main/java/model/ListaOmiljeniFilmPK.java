package model;

import java.io.Serializable;
import jakarta.persistence.*;


@Embeddable
public class ListaOmiljeniFilmPK implements Serializable {
	private static final long serialVersionUID = 1L;

	@Column(insertable=false, updatable=false)
	private int idLista;

	@Column(insertable=false, updatable=false)
	private int idFilm;

	public ListaOmiljeniFilmPK() {
	}
	public int getIdLista() {
		return this.idLista;
	}
	public void setIdLista(int idLista) {
		this.idLista = idLista;
	}
	public int getIdFilm() {
		return this.idFilm;
	}
	public void setIdFilm(int idFilm) {
		this.idFilm = idFilm;
	}

	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof ListaOmiljeniFilmPK)) {
			return false;
		}
		ListaOmiljeniFilmPK castOther = (ListaOmiljeniFilmPK)other;
		return 
			(this.idLista == castOther.idLista)
			&& (this.idFilm == castOther.idFilm);
	}

	public int hashCode() {
		final int prime = 31;
		int hash = 17;
		hash = hash * prime + this.idLista;
		hash = hash * prime + this.idFilm;
		
		return hash;
	}
}