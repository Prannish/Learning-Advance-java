import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Program4 extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("username");

        // Create cookie
        Cookie c = new Cookie("user", name);
        c.setMaxAge(60 * 60); // 1 hour
        res.addCookie(c);

        pw.println("<html><body>");
        pw.println("<h2>Cookie Created</h2>");
        pw.println("<p>Name stored in cookie: <b>" + name + "</b></p>");
        pw.println("</body></html>");

        pw.close();
    }
}
