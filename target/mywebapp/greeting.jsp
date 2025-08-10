<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Greeting</title>
</head>
<body>
<h1>Welcome!</h1>
<p>Name: <%= request.getAttribute("userName") %></p>
<p>Email: <%= request.getAttribute("userEmail") %></p>

<p><a href="${pageContext.request.contextPath}/">Back to home</a></p>
</body>
</html>
