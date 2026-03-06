<%@ page language="java" %>
<html>
<body>

<h2>Simple Interest using JSP</h2>

<form method="get">
    Principal: <input type="text" name="p"><br><br>
    Rate: <input type="text" name="r"><br><br>
    Time: <input type="text" name="t"><br><br>
    <input type="submit">
</form>

<%
    String p = request.getParameter("p");
    String r = request.getParameter("r");
    String t = request.getParameter("t");

    if (p != null && r != null && t != null) {
        double si = (Double.parseDouble(p)
                    * Double.parseDouble(r)
                    * Double.parseDouble(t)) / 100;
%>
    <p>Simple Interest = <b><%= si %></b></p>
<%
    }
%>

</body>
</html>
