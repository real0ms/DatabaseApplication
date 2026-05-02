<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Games</title></head>
<body>
    <h2>Game Catalog</h2>
    <a href="/games/add">Add New Game</a> |
    <a href="/publishers/add">Add New Publisher</a>
    <table border="1" cellpadding="10">
        <tr><th>Title</th><th>Genre</th><th>Publisher</th><th>Actions</th></tr>
        <c:forEach var="game" items="${games}">
            <tr>
                <td>${game.title}</td>
                <td>${game.genre}</td>
                <td>${game.publisher.name}</td>
                <td><a href="/games/edit/${game.id}">Edit</a></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
