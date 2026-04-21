package com.example.demo.DTO;

import jakarta.validation.constraints.Size;

public class PretragaDTO {

    @Size(max = 150, message = "Naziv ne sme biti duži od 150 karaktera.")
    private String naziv;

    private String zanr;

    @Size(max = 100, message = "Ime osobe ne sme biti duže od 100 karaktera.")
    private String osoba;

    private String tip;

    public String getNaziv() {
        return (naziv != null && !naziv.isBlank()) ? naziv : null;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getZanr() {
        return (zanr != null && !zanr.isBlank()) ? zanr : null;
    }

    public void setZanr(String zanr) {
        this.zanr = zanr;
    }

    public String getOsoba() {
        return (osoba != null && !osoba.isBlank()) ? osoba : null;
    }

    public void setOsoba(String osoba) {
        this.osoba = osoba;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public boolean isEmpty() {
        return getNaziv() == null && getZanr() == null && getOsoba() == null;
    }
}