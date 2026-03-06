<%@ page language="java" %>
<%@ page import="javax.servlet.http.Cookie" %>

<html>
<body>

<h2>Cookies in JSP</h2>

<form method="get">
    Enter Name:
    <input type="text" name="username">
    <input type="submit">
</form>

<%
    String name = request.getParameter("username");

    if (name != null) {
        Cookie c = new Cookie("user", name);
        response.addCookie(c);
    }

    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie ck : cookies) {
            if (ck.getName().equals("user")) {
%>
    <p>Cookie Value: <b><%= ck.getValue() %></b></p>
<%
            }
        }
    }
%>

</body>
</html>
