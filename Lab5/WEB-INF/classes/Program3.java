import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Program3 extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        double p = Double.parseDouble(req.getParameter("p"));
        double r = Double.parseDouble(req.getParameter("r"));
        double t = Double.parseDouble(req.getParameter("t"));

        double si = (p * r * t) / 100;

        pw.println("<html><body>");
        pw.println("<h2>Simple Interest Result</h2>");
        pw.println("Principal: " + p + "<br>");
        pw.println("Rate: " + r + "%<br>");
        pw.println("Time: " + t + " years<br>");
        pw.println("<h3>Simple Interest = " + si + "</h3>");
        pw.println("</body></html>");

        pw.close();
    }
}
