<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Gestion des cours</h1>
    <c:if test="${param.ok == 'false'}">
        <p class="error">Refusé : vérifiez les champs. On ne supprime pas un cours qui a des réservations.</p>
    </c:if>
    <form method="post">
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <input type="hidden" name="action" value="create">
        <input name="title" placeholder="Titre" maxlength="100" required>
        <input type="datetime-local" name="startsAt" required>
        <input type="number" name="duration" placeholder="Minutes" min="15" max="240" required>
        <input type="number" name="capacity" placeholder="Places" min="1" max="100" required>
        <select name="room">
            <c:forEach var="r" items="${rooms}">
                <option value="${r.id}"><c:out value="${r.name}"/></option>
            </c:forEach>
        </select>
        <select name="instructor">
            <c:forEach var="i" items="${instructors}">
                <option value="${i.id}"><c:out value="${i.user.fullName}"/></option>
            </c:forEach>
        </select>
        <button>Ajouter</button>
    </form>
    <table>
        <tr><th>Cours</th><th>Date</th><th>Capacité</th><th></th></tr>
        <c:forEach var="fc" items="${classes}">
            <tr>
                <td><a href="${pageContext.request.contextPath}/admin/class-edit?id=${fc.id}"><c:out value="${fc.title}"/></a></td>
                <td>${fc.startsAt}</td>
                <td>
                    <form method="post">
                        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
                        <input type="hidden" name="action" value="capacity">
                        <input type="hidden" name="id" value="${fc.id}">
                        <input type="number" name="capacity" value="${fc.capacity}" min="1" max="100">
                        <button>Modifier</button>
                    </form>
                </td>
                <td>
                    <form method="post">
                        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${fc.id}">
                        <button>Supprimer</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>