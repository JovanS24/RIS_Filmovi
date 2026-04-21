package com.example.demo.DTO;

import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class FilmDTO {

    @NotBlank(message = "Naziv ne sme biti prazan.")
    @Size(max = 150, message = "Naziv ne sme biti duži od 150 karaktera.")
    private String naziv;

    @Size(max = 150, message = "Opis ne sme biti duži od 150 karaktera.")
    private String opis;

    @NotNull(message = "Godina izlaska ne sme biti prazna.")
    @Min(value = 1900, message = "Godina mora biti od 1900.")
    @Max(value = 2030, message = "Godina mora biti do 2030.")
    private Integer godinaIzlaska;

    @NotNull(message = "Trajanje ne sme biti prazno.")
    @Min(value = 1, message = "Trajanje mora biti bar 1 minut.")
    private Integer trajanje;

    private boolean serija;

    private List<Integer> zanrIds;

    private List<Integer> glumacIds;

    private List<String> imeUloga;

    private List<Integer> reziserIds;

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Integer getGodinaIzlaska() {
        return godinaIzlaska;
    }

    public void setGodinaIzlaska(Integer godinaIzlaska) {
        this.godinaIzlaska = godinaIzlaska;
    }

    public Integer getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(Integer trajanje) {
        this.trajanje = trajanje;
    }

    public boolean isSerija() {
        return serija;
    }

    public void setSerija(boolean serija) {
        this.serija = serija;
    }

    public List<Integer> getZanrIds() {
        return zanrIds;
    }

    public void setZanrIds(List<Integer> zanrIds) {
        this.zanrIds = zanrIds;
    }

    public List<Integer> getGlumacIds() {
        return glumacIds;
    }

    public void setGlumacIds(List<Integer> glumacIds) {
        this.glumacIds = glumacIds;
    }

    public List<String> getImeUloga() {
        return imeUloga;
    }

    public void setImeUloga(List<String> imeUloga) {
        this.imeUloga = imeUloga;
    }

    public List<Integer> getReziserIds() {
        return reziserIds;
    }

    public void setReziserIds(List<Integer> reziserIds) {
        this.reziserIds = reziserIds;
    }
}