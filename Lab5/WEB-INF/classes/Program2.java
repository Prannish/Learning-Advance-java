import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Program2 extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("username");

        pw.println("<html><body>");
        pw.println("<h2>Read Data from Servlet</h2>");
        pw.println("<p>Your name is: <b>" + name + "</b></p>");
        pw.println("</body></html>");

        pw.close();
    }
}
