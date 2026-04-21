<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Izmeni - ${film.naziv}</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body { background-color: #1a1a2e; color: #fff; }
        .form-box { background-color: #16213e; border-radius: 10px; padding: 30px; }
        .form-control, .form-select { background-color: #2a2a3d; border-color: #3a3a5c; color: #fff; }
        .form-control:focus, .form-select:focus { background-color: #2a2a3d; color: #fff; }
        .form-check-input:checked { background-color: #e50914; border-color: #e50914; }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i class="bi bi-film"></i> Filmovi</a>
        <a class="nav-link text-light" href="/Filmovi/film/detalji?id=${film.idFilm}"><i class="bi bi-arrow-left"></i> Nazad</a>
    </div>
</nav>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="form-box">
                <h4 class="fw-bold mb-4"><i class="bi bi-pencil"></i> Izmeni: ${film.naziv}</h4>

                <form action="/Filmovi/film/azuriraj" method="post" enctype="multipart/form-data">
                    <input type="hidden" name="idFilm" value="${film.idFilm}">

                    <!-- Naziv i tip -->
                    <div class="row mb-3">
                        <div class="col-md-8">
                            <label class="form-label">Naziv</label>
                            <input type="text" name="naziv" class="form-control" value="${film.naziv}" required>
                        </div>
                        <div class="col-md-4 d-flex align-items-end">
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" name="serija" value="true" id="serijaCheck"
                                       ${film.serija == 1 ? 'checked' : ''}>
                                <label class="form-check-label" for="serijaCheck">Ovo je serija</label>
                            </div>
                        </div>
                    </div>

                    <!-- Opis -->
                    <div class="mb-3">
                        <label class="form-label">Opis</label>
                        <textarea name="opis" class="form-control" rows="2">${film.opis}</textarea>
                    </div>

                    <!-- Godina, trajanje, poster -->
                    <div class="row mb-3">
                        <div class="col-md-4">
                            <label class="form-label">Godina izlaska</label>
                            <input type="number" name="godinaIzlaska" class="form-control" value="${film.godinaIzlaska}" required>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label">Trajanje (min)</label>
                            <input type="number" name="trajanje" class="form-control" value="${film.trajanje}" required>
                        </div>
                        <div class="col-md-4">
                            <label class="form-label">Novi poster</label>
                            <input type="file" name="poster" class="form-control" accept="image/*">
                            <c:if test="${!empty film.posterUrl}">
                                <small class="text-secondary">Trenutni: ${film.posterUrl}</small>
                            </c:if>
                        </div>
                    </div>

                    <!-- Zanrovi -->
                    <div class="mb-3">
                        <label class="form-label">Žanrovi</label>
                        <div class="row">
                            <c:forEach items="${zanrovi}" var="z">
                                <div class="col-auto">
                                    <div class="form-check">
                                        <c:set var="checked" value="false"/>
                                        <c:forEach items="${film.zanrs}" var="fz">
                                            <c:if test="${fz.idZanr == z.idZanr}">
                                                <c:set var="checked" value="true"/>
                                            </c:if>
                                        </c:forEach>
                                        <input class="form-check-input" type="checkbox" name="zanrIds" value="${z.idZanr}"
                                               id="zanr_${z.idZanr}" ${checked ? 'checked' : ''}>
                                        <label class="form-check-label" for="zanr_${z.idZanr}">${z.naziv}</label>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </div>

                    <!-- Reditelji -->
                    <div class="mb-3">
                        <label class="form-label">Reditelji</label>
                        <select name="reziserIds" class="form-select" multiple size="3">
                            <c:forEach items="${glumci}" var="g">
                                <c:set var="selRez" value="false"/>
                                <c:forEach items="${film.filmOsobas}" var="fo">
                                    <c:if test="${fo.reziser == 1 && fo.glumac.idGlumac == g.idGlumac}">
                                        <c:set var="selRez" value="true"/>
                                    </c:if>
                                </c:forEach>
                                <option value="${g.idGlumac}" ${selRez ? 'selected' : ''}>${g.ime} ${g.prezime}</option>
                            </c:forEach>
                        </select>
                        <small class="text-secondary">Drži Ctrl za višestruki izbor</small>
                    </div>

                    <!-- Glumci -->
                    <div class="mb-3">
                        <label class="form-label">Glumci</label>
                        <div id="glumciDiv">
                            <c:set var="imaGlumaca" value="false"/>
                            <c:forEach items="${film.filmOsobas}" var="fo">
                                <c:if test="${fo.reziser == 0}">
                                    <c:set var="imaGlumaca" value="true"/>
                                    <div class="row g-2 mb-2 glumac-row">
                                        <div class="col-md-5">
                                            <select name="glumacIds" class="form-select">
                                 				<option value="">--- Izaberi glumca</option>
                                                <c:forEach items="${glumci}" var="g">
                                                    <option value="${g.idGlumac}" ${fo.glumac.idGlumac == g.idGlumac ? 'selected' : ''}>
                                                        ${g.ime} ${g.prezime}
                                                    </option>
                                                </c:forEach>
                                            </select>
                                        </div>
                                        <div class="col-md-5">
                                            <input type="text" name="imeUloga" class="form-control" value="${fo.imeUloge}" placeholder="Naziv uloge">
                                        </div>
                                        <div class="col-md-2">
                                            <button type="button" class="btn btn-outline-danger w-100" onclick="this.closest('.glumac-row').remove()">-</button>
                                        </div>
                                    </div>
                                </c:if>
                            </c:forEach>

                            <%-- Prazan red ako nema glumaca --%>
                            <c:if test="${!imaGlumaca}">
                                <div class="row g-2 mb-2 glumac-row">
                                    <div class="col-md-5">
                                        <select name="glumacIds" class="form-select">
                                            <option value="">--- Izaberi glumca</option>
                                            <c:forEach items="${glumci}" var="g">
                                                <option value="${g.idGlumac}">${g.ime} ${g.prezime}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="col-md-5">
                                        <input type="text" name="imeUloga" class="form-control">
                                    </div>
                                    <div class="col-md-2">
                                        <button type="button" class="btn btn-outline-light w-100" onclick="dodajGlumca()">+</button>
                                    </div>
                                </div>
                            </c:if>
                        </div>
                        <button type="button" class="btn btn-outline-light btn-sm mt-2" onclick="dodajGlumca()">
                            <i class="bi bi-plus"></i> Dodaj glumca
                        </button>
                    </div>

                    <button type="submit" class="btn btn-danger btn-lg w-100">
                        <i class="bi bi-check-lg"></i> Sačuvaj izmene
                    </button>
                </form>
            </div>
        </div>
    </div>
</div>

<script>
function dodajGlumca() {
    var container = document.getElementById('glumciDiv');
    var first = container.querySelector('.glumac-row');
    var clone = first.cloneNode(true);
    clone.querySelector('select').value = '';
    clone.querySelector('input').value = '';
    var btn = clone.querySelector('button');
    btn.className = 'btn btn-outline-danger w-100';
    btn.textContent = '-';
    btn.onclick = function() { this.closest('.glumac-row').remove(); };
    container.appendChild(clone);
}
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
