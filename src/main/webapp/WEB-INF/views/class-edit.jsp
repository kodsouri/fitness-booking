<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Modifier le cours</h1>
    <form method="post">
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <input type="hidden" name="id" value="${fc.id}">
        <input name="title" value="<c:out value='${fc.title}'/>" maxlength="100" required>
        <input type="datetime-local" name="startsAt" value="${fn:substring(fc.startsAt, 0, 16)}" required>
        <input type="number" name="duration" value="${fc.durationMin}" min="15" max="240" required>
        <select name="room">
            <c:forEach var="r" items="${rooms}">
                <option value="${r.id}" ${r.id == fc.room.id ? 'selected' : ''}><c:out value="${r.name}"/></option>
            </c:forEach>
        </select>
        <select name="instructor">
            <c:forEach var="i" items="${instructors}">
                <option value="${i.id}" ${i.id == fc.instructor.id ? 'selected' : ''}><c:out value="${i.user.fullName}"/></option>
            </c:forEach>
        </select>
        <button>Enregistrer</button>
    </form>
</main>