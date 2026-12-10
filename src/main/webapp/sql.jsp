<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>How to JDBC</title>
        <link rel="stylesheet" href="styles/main.css" type="text/css"/>
    </head>
    <body>
        <section>
            <h1>The SQL Gateway</h1>
            <p>Enter a SQL state   ment and click the execute button</p>
            <p><b>SQL statement:</b></p>
        </section>

        <section>
            <c:if test="${sqlStatement == null}">
                <c:set var="sqlStatement" value="SELECT * FROM users"/>
            </c:if>
        </section>

        <section>
            <form action="sqlGateway" method="post">
                <textarea name="sqlStatement" cols="80" rows="10">${sqlStatement}</textarea><br>
                <input type="hidden" name="action" value="execute">
                <input type="submit" value="Execute">
            </form><br>

            <form action="emailList" method="get">
                <input type="submit" value="Register">
            </form>
        </section>

        <section>
            <p><b>SQL result:</b></p>
            ${sqlResult}
        </section>
    </body>
</html>