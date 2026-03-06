<%@ page language="java" %>

<html>
<body>

<h2>Different JSP Tags</h2>

<%-- Scriptlet tag --%>
<%
    int a = 10;
    int b = 20;
%>

<%-- Expression tag --%>
Sum = <%= a + b %>

<br><br>

<%-- Declaration tag --%>
<%! 
    int square(int x) {
        return x * x;
    }
%>

Square of 5 = <%= square(5) %>

</body>
</html>
