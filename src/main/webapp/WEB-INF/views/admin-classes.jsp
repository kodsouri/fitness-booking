<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Gestion des cours</h1>
    <c:if test="${param.ok == 'false'}">
        <p class="error">Refusé : vérifiez les champs. On ne supprime pas un cours qui a des réservations.</p>
    </c:if>
    <form method="post" novalidate>
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <input type="hidden" name="action" value="create">
        <p><input name="title" placeholder="Titre" maxlength="100" value="<c:out value='${param.title}'/>">
            <c:out value="${errors.title}"/></p>
        <p><input type="datetime-local" name="startsAt" value="<c:out value='${param.startsAt}'/>">
            <c:out value="${errors.startsAt}"/></p>
        <p><input type="number" name="duration" placeholder="Minutes" value="<c:out value='${param.duration}'/>">
            <c:out value="${errors.duration}"/></p>
        <p><input type="number" name="capacity" placeholder="Places" value="<c:out value='${param.capacity}'/>">
            <c:out value="${errors.capacity}"/></p>
        <p><select name="room">
            <c:forEach var="r" items="${rooms}">
                <option value="${r.id}" ${param.room == r.id ? 'selected' : ''}><c:out value="${r.name}"/></option>
            </c:forEach>
        </select> <c:out value="${errors.room}"/></p>
        <p><select name="instructor">
            <c:forEach var="i" items="${instructors}">
                <option value="${i.id}" ${param.instructor == i.id ? 'selected' : ''}><c:out value="${i.user.fullName}"/></option>
            </c:forEach>
        </select> <c:out value="${errors.instructor}"/></p>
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