<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Filmovi - Prijava</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body { background-color: #1a1a2e; color: #fff; height: 100vh; display: flex; align-items: center; }
        .login-box { background: #16213e; border-radius: 15px; overflow: hidden; box-shadow: 0 0 30px rgba(0,0,0,0.4); }
        .login-box img { width: 100%; height: 100%; object-fit: cover; }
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
        <div class="col-lg-10 login-box">
            <div class="row">
                <div class="col-md-6 d-none d-md-block p-0">
                    <img src="/Filmovi/images/logo.png">
                </div>
                <div class="col-md-6 p-5">
                    <h3 class="mb-2 fw-bold">Dobrodošli</h3>
                    <p class="text-secondary mb-4">Unesite podatke za pristup.</p>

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

                    <form action="/Filmovi/auth/login" method="post">
                        <div class="mb-3">
                            <label class="form-label">Korisničko ime</label>
                            <input type="text" name="username" class="form-control form-control-lg" required>
                        </div>
                        <div class="mb-4">
                            <label class="form-label">Lozinka</label>
                            <input type="password" name="password" class="form-control form-control-lg" required>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary btn-lg">Prijavi se</button>
                            <div class="text-center mt-3">
                                <a href="/Filmovi/auth/redirectToRegistracija">Registruj se</a>
                            </div>
                            <hr style="border-color: #3a3a5c;">
                            <div class="text-center">
                                <a href="/Filmovi/auth/gost" class="text-secondary">Nastavi kao gost</a>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
