<nav>
    <b>FitClub</b>
    <a href="${pageContext.request.contextPath}/classes">Cours</a>
    <c:if test="${userSession.role == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/rooms">Salles</a>
        <a href="${pageContext.request.contextPath}/admin/classes">Gestion</a>
        <a href="${pageContext.request.contextPath}/admin/instructors">Instructeurs</a>
    </c:if>
    <span><c:out value="${userSession.fullName}"/></span>
    <form method="post" action="${pageContext.request.contextPath}/logout">
        <input type="hidden" name="csrf" value="${userSession.csrfToken}">
        <button>Quitter</button>
    </form>
</nav>