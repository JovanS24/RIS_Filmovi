<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<title>${film.naziv}- FilmBox</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
<style>
body {
	background-color: #1a1a2e;
	color: #fff;
}

.info-box {
	background-color: #16213e;
	border-radius: 10px;
	padding: 25px;
}

.poster-ph {
	height: 400px;
	background: #2a2a3d;
	display: flex;
	align-items: center;
	justify-content: center;
	border-radius: 10px;
}

.review-box {
	background-color: #1e1e2f;
	border-radius: 8px;
	padding: 15px;
	margin-bottom: 10px;
}

.form-control, .form-select {
	background-color: #2a2a3d;
	border-color: #3a3a5c;
	color: #fff;
}

.form-control:focus, .form-select:focus {
	background-color: #2a2a3d;
	color: #fff;
}

.stars {
	color: #ffc107;
}
</style>
</head>
<body>

	<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
		<div class="container">
			<a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i
				class="bi bi-film"></i> Filmovi</a> <a class="nav-link text-light"
				href="/Filmovi/film/lista"><i class="bi bi-arrow-left"></i>
				Nazad na listu</a>
		</div>
	</nav>

	<div class="container">
		<div class="row">
			<div class="col-md-4 mb-4">
				<c:choose>
					<c:when test="${!empty film.posterUrl}">
						<img src="/Filmovi/${film.posterUrl}" class="img-fluid rounded"
							alt="${film.naziv}">
					</c:when>
					<c:otherwise>
						<div class="poster-ph">
							<i class="bi bi-film" style="font-size: 4rem; color: #3a3a5c;"></i>
						</div>
					</c:otherwise>
				</c:choose>
			</div>

			<div class="col-md-8">
				<div class="info-box">
					<h2 class="fw-bold">${film.naziv}</h2>

					<div class="mb-3">
						<span
							class="badge ${film.serija == 1 ? 'bg-info' : 'bg-success'} me-2">
							${film.serija == 1 ? 'Serija' : 'Film'} </span> <span
							class="text-secondary">${film.godinaIzlaska} &bull;
							${film.trajanje} min</span>
					</div>

					<c:if
						test="${film.prosecnaOcena != null && film.prosecnaOcena > 0}">
						<div class="mb-3">
							<span class="stars" style="font-size: 1.5rem;"> <i
								class="bi bi-star-fill"></i> <fmt:formatNumber
									value="${film.prosecnaOcena}" maxFractionDigits="1" />
							</span> <small class="text-secondary">/ 10 (${recenzije.size()}
								recenzija)</small>
						</div>
					</c:if>

					<div class="mb-3">
						<c:forEach items="${film.zanrs}" var="z">
							<span class="badge bg-danger me-1">${z.naziv}</span>
						</c:forEach>
					</div>

					<c:if test="${!empty film.opis}">
						<p class="text-secondary mb-3">${film.opis}</p>
					</c:if>

					<c:set var="imaReditelja" value="false" />
					<c:forEach items="${film.filmOsobas}" var="fo">
						<c:if test="${fo.reziser == 1}">
							<c:if test="${!imaReditelja}">
								<h6 class="mt-3">
									<i class="bi bi-megaphone"></i> Režija
								</h6>
								<c:set var="imaReditelja" value="true" />
							</c:if>
							<span class="badge bg-secondary me-1">${fo.glumac.ime}
								${fo.glumac.prezime}</span>
						</c:if>
					</c:forEach>

					<c:set var="imaGlumaca" value="false" />
					<c:forEach items="${film.filmOsobas}" var="fo">
						<c:if test="${fo.reziser == 0}">
							<c:if test="${!imaGlumaca}">
								<h6 class="mt-3">
									<i class="bi bi-people"></i> Glumci
								</h6>
								<c:set var="imaGlumaca" value="true" />
							</c:if>
							<span class="badge bg-dark border me-1 mb-1">
								${fo.glumac.ime} ${fo.glumac.prezime} <c:if
									test="${!empty fo.imeUloge}">
									<small class="text-secondary">kao ${fo.imeUloge}</small>
								</c:if>
							</span>
						</c:if>
					</c:forEach>

					<p class="text-secondary mt-3 mb-0">
						<small>Dodao: ${film.korisnik.ime}
							${film.korisnik.prezime}</small>
					</p>

					<c:if
						test="${sessionScope.korisnik.uloga.naziv == 'Admin' || sessionScope.korisnik.uloga.naziv == 'Moderator'}">
						<a href="/Filmovi/film/izmeni?id=${film.idFilm}"
							class="btn btn-outline-warning btn-sm mt-3 me-2"> <i
							class="bi bi-pencil"></i> Izmeni naslov
						</a>
						<a href="/Filmovi/film/obrisi?id=${film.idFilm}"
							class="btn btn-outline-danger btn-sm mt-3"
							onclick="return confirm('Obrisati ${film.naziv}?')"> <i
							class="bi bi-trash"></i> Obriši naslov
						</a>
					</c:if>
				</div>
			</div>
		</div>

		<hr class="my-4" style="border-color: #3a3a5c;">

		<h4 class="mb-3">
			<i class="bi bi-chat-dots"></i> Recenzije
		</h4>

		<c:if test="${!empty sessionScope.korisnik && !vecOcenio}">
			<div class="info-box mb-4">
				<h6 class="fw-bold mb-3">Ostavi recenziju</h6>
				<form action="/Filmovi/film/recenzija/dodaj" method="post">
					<input type="hidden" name="idFilm" value="${film.idFilm}">
					<div class="row g-3">
						<div class="col-md-2">
							<label class="form-label">Ocena</label> <select name="ocena"
								class="form-select" required>
								<c:forEach begin="1" end="10" var="i">
									<option value="${i}">${i}</option>
								</c:forEach>
							</select>
						</div>
						<div class="col-md-8">
							<label class="form-label">Komentar</label> <input type="text"
								name="komentar" class="form-control" maxlength="150"
								placeholder="Vaš utisak...">
						</div>
						<div class="col-md-2 d-flex align-items-end">
							<button type="submit" class="btn btn-danger w-100">Pošalji</button>
						</div>
					</div>
				</form>
			</div>
		</c:if>

		<c:if test="${!empty sessionScope.korisnik && vecOcenio}">
			<div class="alert alert-info">Već ste ostavili recenziju za
				ovaj naslov.</div>
		</c:if>

		<c:if test="${empty sessionScope.korisnik}">
			<div class="alert alert-secondary">
				<a href="/Filmovi/">Prijavite se</a> da biste ostavili recenziju.
			</div>
		</c:if>

		<c:if test="${empty recenzije}">
			<p class="text-secondary">Još nema recenzija.</p>
		</c:if>

		<c:forEach items="${recenzije}" var="r">
			<div class="review-box">
				<div class="d-flex justify-content-between align-items-center">
					<div>
						<strong>${r.korisnik.ime} ${r.korisnik.prezime}</strong> <small
							class="text-secondary ms-2">@${r.korisnik.username}</small>
					</div>
					<div>
						<span class="stars"><i class="bi bi-star-fill"></i>
							${r.ocena}/10</span> <small class="text-secondary ms-2"> <fmt:formatDate
								value="${r.datumRecenzije}" pattern="dd.MM.yyyy" />
						</small>
						<c:if test="${sessionScope.korisnik.uloga.naziv == 'Admin'}">
							<a
								href="/Filmovi/film/recenzija/obrisi?idRecenzija=${r.idRecenzija}&idFilm=${film.idFilm}"
								class="btn btn-outline-danger btn-sm ms-2"
								onclick="return confirm('Obrisati recenziju?')"> <i
								class="bi bi-x"></i>
							</a>
						</c:if>
					</div>
				</div>
				<c:if test="${!empty r.komentar}">
					<p class="mt-2 mb-0 text-secondary">${r.komentar}</p>
				</c:if>
			</div>
		</c:forEach>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
