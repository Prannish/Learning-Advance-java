<%@ page language="java" %>

<html>
<body>

<h2>Exception Handling in JSP (Two Numbers)</h2>

<form method="get">
    Number 1:
    <input type="text" name="n1"><br><br>

    Number 2:
    <input type="text" name="n2"><br><br>

    <input type="submit" value="Divide">
</form>

<%
    String a = request.getParameter("n1");
    String b = request.getParameter("n2");

    if (a != null && b != null) {
        try {
            int x = Integer.parseInt(a);
            int y = Integer.parseInt(b);

            int result = x / y;   // ArithmeticException possible
%>
            <p><b>Result:</b> <%= result %></p>
<%
        } catch (NumberFormatException e) {
%>
            <p style="color:red;">Error: Please enter valid numbers</p>
<%
        } catch (ArithmeticException e) {
%>
            <p style="color:red;">Error: Division by zero is not allowed</p>
<%
        }
    }
%>

</body>
</html>
