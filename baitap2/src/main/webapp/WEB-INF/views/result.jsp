<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<meta charset="UTF-8">
<head><title>Kết quả</title></head>
<body>

<% String msg = (String) request.getAttribute("message"); %>

<% if (msg != null) { %>
<h3><%= msg %></h3>
<% } else { %>
<h3>Từ: <%= request.getAttribute("keyword") %></h3>
<h3>Nghĩa: <%= request.getAttribute("result") %></h3>
<% } %>

<a href="/">Quay lại</a>

</body>
</html>
