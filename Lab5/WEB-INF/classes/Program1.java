import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Program1 extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        pw.println("<html><body>");
        pw.println("<h1>Program 1</h1>");
        pw.println("<p>This is a simple servlet program.</p>");
        pw.println("</body></html>");

        pw.close();
    }
}
