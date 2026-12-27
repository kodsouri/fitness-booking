<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<form class="card login" method="post" action="${pageContext.request.contextPath}/login">
    <h1>FitClub</h1>
    <c:if test="${param.error == '1'}"><p class="error">Email ou mot de passe incorrect.</p></c:if>
    <input type="hidden" name="csrf" value="${userSession.csrfToken}">
    <input type="email" name="email" placeholder="Email" required>
    <input type="password" name="password" placeholder="Mot de passe" required>
    <button>Se connecter</button>
</form>