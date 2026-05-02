<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Game Form</title></head>
<body>
    <h2>Game Details</h2>
    <c:if test="${not empty error}"><p style="color:red;"><b>${error}</b></p></c:if>
    <form action="/games/save" method="post">
        <input type="hidden" name="id" value="${game.id}" />
        Title: <input type="text" name="title" value="${game.title}" required /><br><br>
        Genre: <input type="text" name="genre" value="${game.genre}" required /><br><br>
        Publisher:
        <select name="publisher.id" required>
            <option value="">--Select--</option>
            <c:forEach var="pub" items="${publishers}">
                <option value="${pub.id}" ${pub.id == game.publisher.id ? 'selected' : ''}>${pub.name}</option>
            </c:forEach>
        </select><br><br>
        <button type="submit">Save Game</button>
    </form>
    <a href="/games">Cancel</a>
</body>
</html>
