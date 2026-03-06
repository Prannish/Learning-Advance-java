<%@ page language="java" %>
<html>
<body>

<h2>Session in JSP</h2>

<form method="get">
    Enter Name:
    <input type="text" name="username">
    <input type="submit">
</form>

<%
    String name = request.getParameter("username");

    if (name != null) {
        session.setAttribute("user", name);
    }

    String user = (String) session.getAttribute("user");

    if (user != null) {
%>
    <p>Session Value: <b><%= user %></b></p>
    <p>Session ID: <%= session.getId() %></p>
<%
    }
%>

</body>
</html>
