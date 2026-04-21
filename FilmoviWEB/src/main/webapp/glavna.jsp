<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<title>FilmBox</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
<style>
body { background-color: #1a1a2e; color: #fff; }
.card { background-color: #1e1e2f; border: none; }
.card:hover { transform: translateY(-3px); }
.card img { height: 300px; object-fit: cover; }
.poster-ph { height: 300px; background: #2a2a3d; display: flex; align-items: center; justify-content: center; }
.search-box { background-color: #16213e; border-radius: 10px; padding: 20px; }
.form-control, .form-select { background-color: #2a2a3d; border-color: #3a3a5c; color: #fff; }
.form-control:focus, .form-select:focus { background-color: #2a2a3d; color: #fff; }
.stars { color: #ffc107; }
</style>
</head>
<body>

	<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
		<div class="container">
			<a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i
				class="bi bi-film"></i> Filmovi</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#nav">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="nav">
				<ul class="navbar-nav me-auto">
					<li class="nav-item"><a class="nav-link"
						href="/Filmovi/film/lista">Svi</a></li>
					<li class="nav-item"><a class="nav-link"
						href="/Filmovi/film/lista?tip=film">Filmovi</a></li>
					<li class="nav-item"><a class="nav-link"
						href="/Filmovi/film/lista?tip=serija">Serije</a></li>
					<c:if
						test="${sessionScope.korisnik.uloga.naziv == 'Admin' || sessionScope.korisnik.uloga.naziv == 'Moderator'}">
						<li class="nav-item"><a class="nav-link"
							href="/Filmovi/film/dodaj">Dodaj naslov</a></li>
					</c:if>
					<c:if test="${!empty sessionScope.korisnik}">
						<li class="nav-item"><a class="nav-link"
							href="/Filmovi/lista/moje">Moje liste</a></li>
					</c:if>
					<c:if test="${sessionScope.korisnik.uloga.naziv == 'Admin'}">
						<li class="nav-item"><a class="nav-link text-warning"
							href="/Filmovi/admin/panel">Admin</a></li>
					</c:if>
				</ul>
				<ul class="navbar-nav">
					<c:if test="${!empty sessionScope.korisnik}">
						<li class="nav-item"><span class="nav-link"><i
								class="bi bi-person-circle"></i> ${sessionScope.korisnik.ime}
								(${sessionScope.korisnik.uloga.naziv})</span></li>
						<li class="nav-item"><a class="nav-link"
							href="/Filmovi/auth/logout"><i class="bi bi-box-arrow-right"></i>
								Odjavi se</a></li>
					</c:if>
					<c:if test="${empty sessionScope.korisnik}">
						<li class="nav-item"><a class="nav-link" href="/Filmovi/">Prijavi
								se</a></li>
					</c:if>
				</ul>
			</div>
		</div>
	</nav>

	<div class="container">

		<div class="search-box mb-4">
			<form action="/Filmovi/film/pretraga" method="get">
				<div class="row g-3 align-items-end">
					<div class="col-md-3">
						<label class="form-label">Naziv</label> <input type="text"
							name="naziv" class="form-control" value="${naziv}">
					</div>
					<div class="col-md-3">
						<label class="form-label">Žanr</label> <select name="zanr"
							class="form-select">
							<option value="">-- Svi --</option>
							<c:forEach items="${zanrovi}" var="z">
								<option value="${z.naziv}" ${z.naziv == zanr ? 'selected' : ''}>${z.naziv}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-3">
						<label class="form-label">Glumac / Reditelj</label> <input
							type="text" name="osoba" class="form-control" value="${osoba}">
					</div>
					<div class="col-md-3">
						<button type="submit" class="btn btn-danger w-100">
							<i class="bi bi-search"></i> Pretraži
						</button>
					</div>
				</div>
			</form>
			<c:if test="${!empty errors}">
				<div class="mt-3">
					<c:forEach items="${errors}" var="error">
						<div class="alert alert-danger py-2 mb-1">
							<i class="bi bi-exclamation-circle"></i> ${error.defaultMessage}
						</div>
					</c:forEach>
				</div>
			</c:if>
		</div>

		<div class="mb-4">
			<a href="/Filmovi/film/lista"
				class="btn ${empty tip ? 'btn-danger' : 'btn-outline-light'} btn-sm me-1">Svi</a>
			<a href="/Filmovi/film/lista?tip=film"
				class="btn ${tip == 'film' ? 'btn-danger' : 'btn-outline-light'} btn-sm me-1">Filmovi</a>
			<a href="/Filmovi/film/lista?tip=serija"
				class="btn ${tip == 'serija' ? 'btn-danger' : 'btn-outline-light'} btn-sm">Serije</a>
		</div>

		<c:if test="${!empty poruka}">
			<div class="alert alert-warning">${poruka}</div>
		</c:if>

		<c:if test="${empty filmovi}">
			<div class="text-center py-5 text-secondary">
				<i class="bi bi-film" style="font-size: 3rem;"></i>
				<p class="mt-2">Nema pronađenih naslova.</p>
			</div>
		</c:if>

		<div class="row">
			<c:forEach items="${filmovi}" var="film">
				<div class="col-lg-3 col-md-4 col-sm-6 mb-4">
					<div class="card h-100 rounded-3">
						<a href="/Filmovi/film/detalji?id=${film.idFilm}"
							class="text-decoration-none"> <c:choose>
								<c:when test="${!empty film.posterUrl}">
									<img src="/Filmovi/${film.posterUrl}"
										class="card-img-top rounded-top-3">
								</c:when>
								<c:otherwise>
									<div class="poster-ph rounded-top-3">
										<i class="bi bi-film text-secondary" style="font-size: 3rem;"></i>
									</div>
								</c:otherwise>
							</c:choose>
							<div class="card-body">
								<h6 class="text-white fw-bold mb-1">${film.naziv}</h6>
								<small class="text-secondary">${film.godinaIzlaska}
									&bull; ${film.trajanje} min</small>
								<div class="mt-2">
									<span
										class="badge ${film.serija == 1 ? 'bg-info' : 'bg-success'}">
										${film.serija == 1 ? 'Serija' : 'Film'} </span>
									<c:forEach items="${film.zanrs}" var="z" varStatus="st">
										<c:if test="${st.index < 2}">
											<span class="badge bg-danger">${z.naziv}</span>
										</c:if>
									</c:forEach>
								</div>
								<c:if
									test="${film.prosecnaOcena != null && film.prosecnaOcena > 0}">
									<div class="mt-2 stars">
										<i class="bi bi-star-fill"></i>
										<fmt:formatNumber value="${film.prosecnaOcena}"
											maxFractionDigits="1" />
										/ 10
									</div>
								</c:if>
							</div>
						</a>

						<c:if
							test="${sessionScope.korisnik.uloga.naziv == 'Admin' || sessionScope.korisnik.uloga.naziv == 'Moderator'}">
							<div class="card-footer bg-transparent border-0 p-2">
								<a href="/Filmovi/film/izmeni?id=${film.idFilm}"
									class="btn btn-outline-warning btn-sm w-100 mb-1"> <i
									class="bi bi-pencil"></i> Izmeni
								</a> <a href="/Filmovi/film/obrisi?id=${film.idFilm}"
									class="btn btn-outline-danger btn-sm w-100"
									onclick="return confirm('Obrisati: ${film.naziv}?')"> <i
									class="bi bi-trash"></i> Obriši
								</a>
							</div>
						</c:if>
					</div>
				</div>
			</c:forEach>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
