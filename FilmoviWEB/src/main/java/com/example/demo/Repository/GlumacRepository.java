package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Glumac;

public interface GlumacRepository extends JpaRepository<Glumac, Integer> {
	Glumac findByImeAndPrezime(String ime, String prezime);
}