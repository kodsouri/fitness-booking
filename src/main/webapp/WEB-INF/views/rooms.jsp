<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Salles</h1>
    <c:if test="${param.error == '1'}"><p class="error">Nom vide ou déjà utilisé.</p></c:if>
    <c:if test="${param.ok == 'false'}"><p class="error">Refusé : nom invalide, ou salle utilisée par un cours.</p></c:if>
    <form method="post" action="${pageContext.request.contextPath}/rooms">
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <input name="name" placeholder="Nom de la salle" required>
        <button>Ajouter</button>
    </form>
    <table>
        <c:forEach var="room" items="${rooms}">
            <tr>
                <td>
                    <form method="post" action="${pageContext.request.contextPath}/admin/room-edit">
                        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
                        <input type="hidden" name="id" value="${room.id}">
                        <input name="name" value="<c:out value='${room.name}'/>" required>
                        <button name="action" value="rename">Renommer</button>
                        <button name="action" value="delete">Supprimer</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>