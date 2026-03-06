<%@ page language="java" %>
<html>
<body>

<h2>Product of 3 Numbers</h2>

<form method="get">
    A: <input type="text" name="a"><br><br>
    B: <input type="text" name="b"><br><br>
    C: <input type="text" name="c"><br><br>
    <input type="submit">
</form>

<%
    String a = request.getParameter("a");
    String b = request.getParameter("b");
    String c = request.getParameter("c");

    if (a != null && b != null && c != null) {
        int product = Integer.parseInt(a)
                     * Integer.parseInt(b)
                     * Integer.parseInt(c);
%>
    <p>Product = <b><%= product %></b></p>
<%
    }
%>

</body>
</html>
