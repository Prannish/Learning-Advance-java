import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Program6 extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("username");
        String college = req.getParameter("college");

        pw.println("<html><body>");
        pw.println("<h2>Hidden Field Output</h2>");
        pw.println("Name: " + name + "<br>");
        pw.println("College: " + college);
        pw.println("</body></html>");

        pw.close();
    }
}
