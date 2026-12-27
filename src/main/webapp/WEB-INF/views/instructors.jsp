<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Instructeurs</h1>
    <form method="post">
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <p><input name="name" placeholder="Nom" value="<c:out value='${param.name}'/>"> <c:out value="${errors.name}"/></p>
        <p><input name="email" placeholder="Email" value="<c:out value='${param.email}'/>"> <c:out value="${errors.email}"/></p>
        <p><input type="password" name="password" placeholder="Mot de passe"> <c:out value="${errors.password}"/></p>
        <p><input name="speciality" placeholder="Spécialité" value="<c:out value='${param.speciality}'/>"> <c:out value="${errors.speciality}"/></p>
        <button>Ajouter</button>
    </form>
    <table>
        <tr><th>Nom</th><th>Spécialité</th></tr>
        <c:forEach var="i" items="${instructors}">
            <tr><td><c:out value="${i.user.fullName}"/></td><td><c:out value="${i.speciality}"/></td></tr>
        </c:forEach>
    </table>
</main>