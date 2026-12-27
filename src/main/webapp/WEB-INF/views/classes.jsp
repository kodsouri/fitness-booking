<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<%@ include file="nav.jsp" %>
<main class="card">
    <h1>Prochains cours</h1>
    <c:if test="${param.ok == 'false'}"><p class="error">Action impossible.</p></c:if>
    <table>
        <tr><th>Cours</th><th>Date</th><th>Salle</th><th>Coach</th><th>Places</th><th></th></tr>
        <c:forEach var="fc" items="${classes}">
            <tr>
                <td><c:out value="${fc.title}"/></td>
                <td>${fn:replace(fc.startsAt, 'T', ' ')}</td>
                <td><c:out value="${fc.room.name}"/></td>
                <td><c:out value="${fc.instructor.user.fullName}"/></td>
                <td>${free[fc.id]} / ${fc.capacity}</td>
                <td>
                    <c:if test="${userSession.role == 'MEMBER'}">
                        <c:choose>
                            <c:when test="${not empty booked[fc.id]}">
                                <c:set var="action" value="cancel"/><c:set var="target" value="${booked[fc.id]}"/>
                                <c:set var="label" value="Annuler"/>
                            </c:when>
                            <c:when test="${not empty positions[fc.id]}">
                                Attente n&deg; ${positions[fc.id]}
                                <c:set var="action" value="leave"/><c:set var="target" value="${fc.id}"/>
                                <c:set var="label" value="Sortir"/>
                            </c:when>
                            <c:when test="${free[fc.id] > 0}">
                                <c:set var="action" value="book"/><c:set var="target" value="${fc.id}"/>
                                <c:set var="label" value="Réserver"/>
                            </c:when>
                            <c:otherwise>
                                <c:set var="action" value="join"/><c:set var="target" value="${fc.id}"/>
                                <c:set var="label" value="Liste d'attente"/>
                            </c:otherwise>
                        </c:choose>
                        <form method="post" action="${pageContext.request.contextPath}/bookings">
                            <input type="hidden" name="csrf" value="${userSession.csrfToken}">
                            <input type="hidden" name="action" value="${action}">
                            <input type="hidden" name="id" value="${target}">
                            <button>${label}</button>
                        </form>
                    </c:if>
                    <c:if test="${userSession.role != 'MEMBER'}">
                        <a href="${pageContext.request.contextPath}/roster?id=${fc.id}">Inscrits</a>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
</main>