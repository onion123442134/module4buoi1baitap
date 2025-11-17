<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chuyển đổi tiền tệ</title>
</head>
<body>

<h2>Chuyển đổi USD → VND</h2>

<form action="convert" method="post">

    Tỉ giá (VND / 1 USD):
    <input type="number" name="rate" step="0.01" required><br><br>

    Số USD:
    <input type="number" name="usd" step="0.01" required><br><br>

    <button type="submit">Chuyển đổi</button>

</form>

</body>
</html>
