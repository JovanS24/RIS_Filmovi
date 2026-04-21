<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dodaj naslov</title>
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

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i class="bi bi-film"></i> FilmBox</a>
        <a class="nav-link text-light" href="/Filmovi/film/lista"><i class="bi bi-arrow-left"></i> Nazad</a>
    </div>
</nav>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="form-box">
                <h4 class="fw-bold mb-4"><i class="bi bi-plus-circle"></i> Dodaj novi naslov</h4>

                <c:if test="${!empty errors}">
                    <div class="alert alert-danger p-2 mb-3">
                        <c:forEach items="${errors}" var="e">
                            <div>• ${e.defaultMessage}</div>
                        </c:forEach>
                    </div>
                </c:if>

                <c:if test="${!empty poruka}">
                    <div class="alert alert-warning p-2 mb-3">${poruka}</div>
                </c:if>

                <form action="/Filmovi/film/sacuvaj" method="post" enctype="multipart/form-data">

                    <!-- Naziv i tip -->
                    <div class="row mb-3">
                        <div class="col-md-8">
                            <label class="form-label">Naziv</label>
                            <input type="text" name="naziv" class="form-control">
                        </div>
                        <div class="col-md-4 d-flex align-items-end">
                            <div class="form-check">
                                <input class="form-check-input" type="checkbox" name="serija" value="true" id="serijaCheck">
                                <label class="form-check-label" for="serijaCheck">Ovo je serija</label>
                            </div>
                        </div>
                    </div>

                    <!-- Opis -->
                    <div class="mb-3">
                        <label class="form-label">Opis</label>
                        <textarea name="opis" class="form-control" rows="2" maxlength="150"></textarea>
                    </div>

                    <!-- Godina, trajanje, poster -->
                    <div class="row mb-3">
                        <div class="col-md-4">
                            <label class="form-label">Godina izlaska</label>
                            <input type="number" name="godinaIzlaska" class="form-control" min="1900" max="2030">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label">Trajanje (min)</label>
                            <input type="number" name="trajanje" class="form-control" min="1">
                        </div>
                        <div class="col-md-4">
                            <label class="form-label">Poster</label>
                            <input type="file" name="poster" class="form-control" accept="image/*">
                        </div>
                    </div>

                    <!-- Zanrovi -->
                    <div class="mb-3">
                        <label class="form-label">Žanrovi</label>
                        <div class="row">
                            <c:forEach items="${zanrovi}" var="z">
                                <div class="col-auto">
                                    <div class="form-check">
                                        <input class="form-check-input" type="checkbox" name="zanrIds" value="${z.idZanr}" id="zanr_${z.idZanr}">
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
                                <option value="${g.idGlumac}">${g.ime} ${g.prezime}</option>
                            </c:forEach>
                        </select>
                        <small class="text-secondary">Drži Ctrl za višestruki izbor</small>
                    </div>

                    <!-- Glumci -->
                    <div class="mb-3">
                        <label class="form-label">Glumci</label>
                        <div id="glumciDiv">
                            <div class="row g-2 mb-2 glumac-row">
                                <div class="col-md-5">
                                    <select name="glumacIds" class="form-select">
                                        <option value="">-- Izaberi glumca --</option>
                                        <c:forEach items="${glumci}" var="g">
                                            <option value="${g.idGlumac}">${g.ime} ${g.prezime}</option>
                                        </c:forEach>
                                    </select>
                                </div>
                                <div class="col-md-5">
                                    <input type="text" name="imeUloga" class="form-control" placeholder="Naziv uloge">
                                </div>
                                <div class="col-md-2">
                                    <button type="button" class="btn btn-outline-light w-100" onclick="dodajGlumca()">+</button>
                                </div>
                            </div>
                        </div>
                    </div>

                    <button type="submit" class="btn btn-danger btn-lg w-100">
                        <i class="bi bi-check-lg"></i> Sačuvaj naslov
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
    container.appendChild(clone);
}
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
