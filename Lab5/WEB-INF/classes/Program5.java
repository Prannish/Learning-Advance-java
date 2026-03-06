import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Program5 extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("username");

        // Create or get session
        HttpSession session = req.getSession();
        session.setAttribute("user", name);

        pw.println("<html><body>");
        pw.println("<h2>HttpSession Created</h2>");
        pw.println("<p>Name stored in session: <b>" + name + "</b></p>");
        pw.println("<p>Session ID: " + session.getId() + "</p>");
        pw.println("</body></html>");

        pw.close();
    }
}
