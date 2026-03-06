<%@ page language="java" %>
<html>
<body>

<h2>Read Data from JSP</h2>

<form method="get">
    Enter Name:
    <input type="text" name="username">
    <input type="submit">
</form>

<%
    String name = request.getParameter("username");
    if (name != null) {
%>
    <p>Your name is: <b><%= name %></b></p>
<%
    }
%>

</body>
</html>
