<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Moje liste</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <style>
        body { background-color: #1a1a2e; color: #fff; }
        .info-box { background-color: #16213e; border-radius: 10px; padding: 25px; }
        .form-control { background-color: #2a2a3d; border-color: #3a3a5c; color: #fff; }
        .form-control:focus { background-color: #2a2a3d; color: #fff; border-color: #e50914; }
        .lista-card { background-color: #1e1e2f; border-radius: 8px; padding: 20px; margin-bottom: 10px; transition: transform 0.2s; }
        .lista-card:hover { transform: translateY(-2px); }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i class="bi bi-film"></i> Filmovi</a>
        <a class="nav-link text-light" href="/Filmovi/film/lista"><i class="bi bi-arrow-left"></i> Nazad</a>
    </div>
</nav>

<div class="container">

    <!-- Kreiraj novu listu -->
    <div class="info-box mb-4">
        <h5 class="fw-bold mb-3"><i class="bi bi-plus-circle"></i> Kreiraj novu listu</h5>
        <form action="/Filmovi/lista/kreiraj" method="post">
            <div class="row g-3 align-items-end">
                <div class="col-md-9">
                    <input type="text" name="naziv" class="form-control" placeholder="Naziv liste..." required>
                </div>
                <div class="col-md-3">
                    <button type="submit" class="btn btn-danger w-100">Kreiraj</button>
                </div>
            </div>
        </form>
    </div>

    <!-- Moje liste -->
    <h5 class="fw-bold mb-3"><i class="bi bi-heart"></i> Moje liste (${liste.size()})</h5>

    <c:if test="${empty liste}">
        <div class="text-center py-5 text-secondary">
            <i class="bi bi-heart" style="font-size: 3rem;"></i>
            <p class="mt-2">Nemate nijednu listu.</p>
        </div>
    </c:if>

    <c:forEach items="${liste}" var="l">
        <div class="lista-card d-flex justify-content-between align-items-center">
            <div>
                <a href="/Filmovi/lista/detalji?id=${l.idLista}" class="text-decoration-none text-white">
                    <h6 class="fw-bold mb-1"><i class="bi bi-collection-play"></i> ${l.naziv}</h6>
                    <small class="text-secondary">${l.listaOmiljeniFilms.size()} naslova</small>
                </a>
            </div>
            <a href="/Filmovi/lista/obrisi?id=${l.idLista}" class="btn btn-outline-danger btn-sm"
               onclick="return confirm('Obrisati listu: ${l.naziv}?')">
                <i class="bi bi-trash"></i>
            </a>
        </div>
    </c:forEach>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
