<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registracija</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body { background-color: #1a1a2e; color: #fff; min-height: 100vh; display: flex; align-items: center; }
        .reg-box { background: #16213e; border-radius: 15px; padding: 40px; box-shadow: 0 0 30px rgba(0,0,0,0.4); }
        .form-control { background-color: #2a2a3d; border-color: #3a3a5c; color: #fff; }
        .form-control:focus { background-color: #2a2a3d; color: #fff; border-color: #e50914; }
        .btn-primary { background-color: #e50914; border-color: #e50914; }
        .btn-primary:hover { background-color: #b0070f; }
        a { color: #e50914; }
        a:hover { color: #ff6b6b; }
    </style>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-6 reg-box">
            <h3 class="mb-4 fw-bold text-center">Registracija</h3>

            <c:if test="${!empty errors}">
                <div class="alert alert-danger p-2 mb-3">
                    <c:forEach items="${errors}" var="e">
                        <div>• ${e.defaultMessage}</div>
                    </c:forEach>
                </div>
            </c:if>

            <c:if test="${!empty poruka}">
                <div class="alert alert-warning p-2 text-center mb-3">${poruka}</div>
            </c:if>

            <form action="/Filmovi/auth/registracija" method="post">
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Ime</label>
                        <input type="text" name="ime" class="form-control">
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Prezime</label>
                        <input type="text" name="prezime" class="form-control">
                    </div>
                </div>
                <div class="mb-3">
                    <label class="form-label">Korisničko ime</label>
                    <input type="text" name="username" class="form-control">
                </div>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" name="email" class="form-control">
                </div>
                <div class="mb-4">
                    <label class="form-label">Lozinka</label>
                    <input type="password" name="lozinka" class="form-control">
                </div>
                <div class="d-grid">
                    <button type="submit" class="btn btn-primary btn-lg">Registruj se</button>
                </div>
                <div class="text-center mt-3">
                    <a href="/Filmovi/">Prijavi se</a>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
