<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add New Publisher</title>
</head>
<body>
    <h1>Add a New Publisher</h1>

    <c:if test="${not empty error}">
        <div style="color: red; font-weight: bold; margin-bottom: 15px;">
            ${error}
        </div>
    </c:if>

    <form action="/publishers/save" method="post">
        
        <label>Publisher Name:</label>
        <input type="text" id="name" name="name" required />
        
        <br><br>
        <button type="submit">Save Publisher</button>
    </form>
    
    <br>
    <a href="/games">Cancel and go back to Games</a>
</body>
</html>
