<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Salles</h1>
    <c:if test="${param.error == '1'}"><p class="error">Nom vide ou déjà utilisé.</p></c:if>
    <form method="post" action="${pageContext.request.contextPath}/rooms">
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <input name="name" placeholder="Nom de la salle" required>
        <button>Ajouter</button>
    </form>
    <ul>
        <c:forEach var="room" items="${rooms}">
            <li><c:out value="${room.name}"/></li>
        </c:forEach>
    </ul>
</main>