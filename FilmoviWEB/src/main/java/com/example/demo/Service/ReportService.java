package com.example.demo.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.FilmRepository;
import com.example.demo.Repository.KorisnikRepository;
import com.example.demo.Repository.RecenzijaRepository;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Service
public class ReportService {

    @Autowired
    FilmRepository filmRepo;

    @Autowired
    KorisnikRepository korisnikRepo;

    @Autowired
    RecenzijaRepository recenzijaRepo;

    public JasperPrint listaFilmova() throws JRException, IOException {
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(filmRepo.findAll());
        InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/listaFilmova.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
        Map<String, Object> params = new HashMap<String, Object>();
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
        inputStream.close();
        return jasperPrint;
    }

    public JasperPrint recenzijeZaFilm(Integer idFilm) throws JRException, IOException {
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(recenzijaRepo.findByFilm(idFilm));
        InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/recenzijeZaFilm.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("nazivFilma", filmRepo.findById(idFilm).get().getNaziv());
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
        inputStream.close();
        return jasperPrint;
    }

    public JasperPrint top10Filmova() throws JRException, IOException {
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(filmRepo.top10PoOceni());
        InputStream inputStream = this.getClass().getResourceAsStream("/jasperreports/top10Filmova.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);
        Map<String, Object> params = new HashMap<String, Object>();
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
        inputStream.close();
        return jasperPrint;
    }
}