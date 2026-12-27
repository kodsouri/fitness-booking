<%@ page contentType="text/html; charset=UTF-8" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<main class="card login">
    <h1>Erreur ${requestScope['jakarta.servlet.error.status_code']}</h1>
    <p>La demande n'a pas pu être traitée.</p>
    <a href="${pageContext.request.contextPath}/classes">Retour aux cours</a>
</main>