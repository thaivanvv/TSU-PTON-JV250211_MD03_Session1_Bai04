<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
    <form action="changeToUSD" method="post">
        <h1>Chuyen doi tien te</h1>

        <lable for="rate">RATE</lable><br>
        <input name="rate" type="number"><br>

        <lable for="usd">USD</lable><br>
        <input name="usd" type="number"><br>

        <button type="submit">Covert</button>
    </form>
</body>
</html>