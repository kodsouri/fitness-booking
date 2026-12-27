<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Liste des inscrits</h1>
    <c:if test="${empty members}"><p>Aucune réservation.</p></c:if>
    <ol>
        <c:forEach var="m" items="${members}">
            <li><c:out value="${m}"/></li>
        </c:forEach>
    </ol>
</main>