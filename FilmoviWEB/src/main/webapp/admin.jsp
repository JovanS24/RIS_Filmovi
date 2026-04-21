<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Admin panel</title>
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

.form-control, .form-select {
	background-color: #2a2a3d;
	border-color: #3a3a5c;
	color: #fff;
}

.form-control:focus, .form-select:focus {
	background-color: #2a2a3d;
	color: #fff;
	border-color: #e50914;
}

.table {
	color: #fff;
}

.table td, .table th {
	border-color: #3a3a5c;
	vertical-align: middle;
}
</style>
</head>
<body>

	<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
		<div class="container">
			<a class="navbar-brand fw-bold" href="/Filmovi/film/lista"><i
				class="bi bi-film"></i> Filmovi</a> <span
				class="navbar-text text-warning"><i class="bi bi-shield-lock"></i>
				Admin panel</span> <a class="nav-link text-light"
				href="/Filmovi/film/lista"><i class="bi bi-arrow-left"></i>
				Nazad</a>
		</div>
	</nav>
	<c:if test="${!empty sessionScope.poruka}">
				<div class="alert alert-warning alert-dismissible fade show"
					role="alert">
					${sessionScope.poruka}
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
				<c:remove var="poruka" scope="session" />
	</c:if>
	<c:if test="${!empty sessionScope.poruka1}">
				<div class="alert alert-success alert-dismissible fade show"
					role="alert">
					${sessionScope.poruka1}
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
				<c:remove var="poruka1" scope="session" />
	</c:if>
	<div class="container">

		<!-- ===== ZANROVI ===== -->
		<div class="info-box mb-4">
			<h5 class="fw-bold mb-3">
				<i class="bi bi-plus-circle"></i> Dodaj žanr
			</h5>
			<form action="/Filmovi/admin/zanr/dodaj" method="post">
				<div class="row g-3 align-items-end">
					<div class="col-md-4">
						<label class="form-label">Naziv</label> <input type="text"
							name="naziv" class="form-control" required>
					</div>
					<div class="col-md-5">
						<label class="form-label">Opis</label> <input type="text"
							name="opis" class="form-control">
					</div>
					<div class="col-md-3">
						<button type="submit" class="btn btn-danger w-100">Dodaj</button>
					</div>
				</div>
			</form>
		</div>

		<div class="info-box mb-4">
			<h5 class="fw-bold mb-3">
				<i class="bi bi-tags"></i> Žanrovi (${zanrovi.size()})
			</h5>
			<c:if test="${empty zanrovi}">
				<p class="text-secondary">Nema žanrova.</p>
			</c:if>
			<c:if test="${!empty zanrovi}">
				<table class="table table-dark table-hover">
					<thead>
						<tr>
							<th>ID</th>
							<th>Naziv</th>
							<th>Opis</th>
							<th>Akcije</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${zanrovi}" var="z">
							<tr>
								<td>${z.idZanr}</td>
								<td>
									<form action="/Filmovi/admin/zanr/izmeni" method="post"
										class="d-inline">
										<input type="hidden" name="id" value="${z.idZanr}"> <input
											type="text" name="naziv" value="${z.naziv}"
											class="form-control form-control-sm d-inline"
											style="width: 150px;">
								</td>
								<td><input type="text" name="opis" value="${z.opis}"
									class="form-control form-control-sm d-inline"
									style="width: 200px;"></td>
								<td>
									<button type="submit" class="btn btn-outline-warning btn-sm">
										<i class="bi bi-pencil"></i>
									</button>
									</form> <a href="/Filmovi/admin/zanr/obrisi?id=${z.idZanr}"
									class="btn btn-outline-danger btn-sm"
									onclick="return confirm('Obrisati žanr: ${z.naziv}?')"> <i
										class="bi bi-trash"></i>
								</a>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</c:if>
		</div>
		<c:if test="${!empty sessionScope.poruka2}">
			<div class="alert alert-warning alert-dismissible fade show"
				role="alert">
				${sessionScope.poruka2}
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			</div>
			<c:remove var="poruka2" scope="session" />
		</c:if>
		<c:if test="${!empty sessionScope.poruka3}">
			<div class="alert alert-success alert-dismissible fade show"
				role="alert">
				${sessionScope.poruka3}
				<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
			</div>
			<c:remove var="poruka3" scope="session" />
		</c:if>
		<!-- ===== GLUMCI / REDITELJI ===== -->
		<div class="info-box mb-4">
			<h5 class="fw-bold mb-3">
				<i class="bi bi-person-plus"></i> Dodaj glumca / reditelja
			</h5>
			<form action="/Filmovi/admin/osoba/dodaj" method="post">
				<div class="row g-3 align-items-end">
					<div class="col-md-3">
						<label class="form-label">Ime</label> <input type="text"
							name="ime" class="form-control" required>
					</div>
					<div class="col-md-3">
						<label class="form-label">Prezime</label> <input type="text"
							name="prezime" class="form-control" required>
					</div>
					<div class="col-md-4">
						<label class="form-label">Biografija</label> <input type="text"
							name="biografija" class="form-control">
					</div>
					<div class="col-md-2">
						<button type="submit" class="btn btn-danger w-100">Dodaj</button>
					</div>
				</div>
			</form>
		</div>

		<div class="info-box mb-4">
			<h5 class="fw-bold mb-3">
				<i class="bi bi-camera-reels"></i> Glumci / Reditelji
				(${glumci.size()})
			</h5>
			<c:if test="${empty glumci}">
				<p class="text-secondary">Nema osoba.</p>
			</c:if>
			<c:if test="${!empty glumci}">
				<table class="table table-dark table-hover">
					<thead>
						<tr>
							<th>ID</th>
							<th>Ime</th>
							<th>Prezime</th>
							<th>Akcije</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${glumci}" var="g">
							<tr>
								<td>${g.idGlumac}</td>
								<td>
									<form action="/Filmovi/admin/osoba/izmeni" method="post"
										class="d-inline">
										<input type="hidden" name="id" value="${g.idGlumac}">
										<input type="text" name="ime" value="${g.ime}"
											class="form-control form-control-sm d-inline"
											style="width: 150px;">
								</td>
								<td><input type="text" name="prezime" value="${g.prezime}"
									class="form-control form-control-sm d-inline"
									style="width: 150px;"></td>
								<td>
									<button type="submit" class="btn btn-outline-warning btn-sm">
										<i class="bi bi-pencil"></i>
									</button>
									</form> <a href="/Filmovi/admin/osoba/obrisi?id=${g.idGlumac}"
									class="btn btn-outline-danger btn-sm"
									onclick="return confirm('Obrisati: ${g.ime} ${g.prezime}?')">
										<i class="bi bi-trash"></i>
								</a>
								</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</c:if>
		</div>

		<!-- ===== KORISNICI ===== -->
		<div class="info-box">
			<h5 class="fw-bold mb-3">
				<i class="bi bi-people"></i> Korisnici (${korisnici.size()})
			</h5>
			<c:if test="${!empty korisnici}">
				<table class="table table-dark table-hover">
					<thead>
						<tr>
							<th>ID</th>
							<th>Username</th>
							<th>Ime</th>
							<th>Email</th>
							<th>Uloga</th>
							<th>Akcije</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach items="${korisnici}" var="k">
							<tr>
								<td>${k.idKorisnik}</td>
								<td>${k.username}</td>
								<td>${k.ime} ${k.prezime}</td>
								<td><small class="text-secondary">${k.email}</small></td>
								<td>
									<form action="/Filmovi/admin/korisnik/uloga" method="post"
										class="d-inline">
										<input type="hidden" name="idKorisnik" value="${k.idKorisnik}">
										<select name="idUloga"
											class="form-select form-select-sm d-inline"
											style="width: 130px;" onchange="this.form.submit()">
											<c:forEach items="${uloge}" var="u">
												<option value="${u.idUloga}"
													${k.uloga.idUloga == u.idUloga ? 'selected' : ''}>${u.naziv}</option>
											</c:forEach>
										</select>
									</form>
								</td>
								<td><c:if
										test="${k.idKorisnik != sessionScope.korisnik.idKorisnik}">
										<a href="/Filmovi/admin/korisnik/obrisi?id=${k.idKorisnik}"
											class="btn btn-outline-danger btn-sm"
											onclick="return confirm('Obrisati korisnika: ${k.username}?')">
											<i class="bi bi-trash"></i>
										</a>
									</c:if> <c:if
										test="${k.idKorisnik == sessionScope.korisnik.idKorisnik}">
										<span class="badge bg-success">Ti</span>
									</c:if></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</c:if>
		</div>
		<div class="info-box mb-4">
			<h5 class="fw-bold mb-3">
				<i class="bi bi-file-earmark-pdf"></i> Izveštaji (JasperReports)
			</h5>
			<div class="row g-3 align-items-end">
				<div class="col-md-3">
					<a href="/Filmovi/admin/izvestaj/filmovi"
						class="btn btn-outline-light w-100"> <i class="bi bi-film"></i>
						Lista filmova
					</a>
				</div>
				<div class="col-md-3">
					<a href="/Filmovi/admin/izvestaj/top10"
						class="btn btn-outline-light w-100"> <i class="bi bi-trophy"></i>
						Top 10 filmova
					</a>
				</div>
				<div class="col-md-4">
					<form action="/Filmovi/admin/izvestaj/recenzije" method="post"
						class="d-flex gap-2">
						<select name="film" class="form-select" required>
							<option value="">-- Film --</option>
							<c:forEach items="${filmovi}" var="f">
								<option value="${f.idFilm}">${f.naziv}</option>
							</c:forEach>
						</select>
						<button type="submit" class="btn btn-outline-light">
							<i class="bi bi-chat-dots"></i> Recenzije
						</button>
					</form>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
