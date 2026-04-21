<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>${lista.naziv} - Moje liste</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body { background-color: #1a1a2e; color: #fff; }
        .info-box { background-color: #16213e; border-radius: 10px; padding: 25px; }
        .form-select { background-color: #2a2a3d; border-color: #3a3a5c; color: #fff; }
        .form-select:focus { background-color: #2a2a3d; color: #fff; border-color: #e50914; }
        .card { background-color: #1e1e2f; border: none; }
        .card img { height: 250px; object-fit: cover; }
        .poster-ph { height: 250px; background: #2a2a3d; display: flex; align-items: center; justify-content: center; }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i class="bi bi-film"></i> Filmovi</a>
        <a class="nav-link text-light" href="/Filmovi/lista/moje"><i class="bi bi-arrow-left"></i> Nazad na liste</a>
    </div>
</nav>

<div class="container">

    <h4 class="fw-bold mb-4"><i class="bi bi-collection-play"></i> ${lista.naziv}</h4>

    <!-- Dodaj film u listu -->
    <div class="info-box mb-4">
        <form action="/Filmovi/lista/dodajFilm" method="post">
            <input type="hidden" name="idLista" value="${lista.idLista}">
            <div class="row g-3 align-items-end">
                <div class="col-md-9">
                    <label class="form-label">Dodaj naslov u listu</label>
                    <select name="idFilm" class="form-select" required>
                        <option value="">-- Izaberi naslov --</option>
                        <c:forEach items="${sviFilmovi}" var="f">
                            <option value="${f.idFilm}">${f.naziv} (${f.godinaIzlaska})</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-3">
                    <button type="submit" class="btn btn-danger w-100">Dodaj</button>
                </div>
            </div>
        </form>
    </div>

    <!-- Filmovi u listi -->
    <c:if test="${empty filmovi}">
        <div class="text-center py-5 text-secondary">
            <i class="bi bi-collection" style="font-size: 3rem;"></i>
            <p class="mt-2">Lista je prazna.</p>
        </div>
    </c:if>

    <div class="row">
        <c:forEach items="${filmovi}" var="lf">
            <div class="col-lg-3 col-md-4 col-sm-6 mb-4">
                <div class="card h-100 rounded-3">
                    <a href="/Filmovi/film/detalji?id=${lf.film.idFilm}" class="text-decoration-none">
                        <c:choose>
                            <c:when test="${!empty lf.film.posterUrl}">
                                <img src="/Filmovi/${lf.film.posterUrl}" class="card-img-top rounded-top-3">
                            </c:when>
                            <c:otherwise>
                                <div class="poster-ph rounded-top-3">
                                    <i class="bi bi-film text-secondary" style="font-size: 3rem;"></i>
                                </div>
                            </c:otherwise>
                        </c:choose>
                        <div class="card-body">
                            <h6 class="text-white fw-bold mb-1">${lf.film.naziv}</h6>
                            <small class="text-secondary">${lf.film.godinaIzlaska} &bull; ${lf.film.trajanje} min</small>
                            <div class="mt-1">
                                <small class="text-secondary">
                                    Dodato: <fmt:formatDate value="${lf.datumDodavanja}" pattern="dd.MM.yyyy"/>
                                </small>
                            </div>
                        </div>
                    </a>
                    <div class="card-footer bg-transparent border-0 p-2">
                        <a href="/Filmovi/lista/obrisiFilm?idLista=${lista.idLista}&idFilm=${lf.film.idFilm}"
                           class="btn btn-outline-danger btn-sm w-100"
                           onclick="return confirm('Ukloniti ${lf.film.naziv} iz liste?')">
                            <i class="bi bi-x"></i> Ukloni
                        </a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
