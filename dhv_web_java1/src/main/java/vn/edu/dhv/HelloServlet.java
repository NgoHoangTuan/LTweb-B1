package vn.edu.dhv;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "HelloServlet", urlPatterns = {"/hello"})
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        if (name == null || name.isBlank()) {
            name = "Thế giới";
        }

        response.setContentType("text/html; charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"vi\">");
            out.println("<head>");
            out.println("  <meta charset=\"UTF-8\"> ");
            out.println("  <title>Xin chào</title>");
            out.println("  <style>");
            out.println("    body { font-family: Arial, sans-serif; background: #f7f9fc; color: #222; margin: 0; padding: 40px; }");
            out.println("    .card { max-width: 600px; margin: auto; background: white; padding: 24px; border-radius: 12px; box-shadow: 0 8px 30px rgba(0,0,0,0.08); }");
            out.println("    a { color: #007bff; text-decoration: none; }");
            out.println("    a:hover { text-decoration: underline; }");
            out.println("  </style>");
            out.println("</head>");
            out.println("<body>");
            out.println("  <div class=\"card\"> ");
            out.println("    <h1>Xin chào, " + escapeHtml(name) + "!</h1>");
            out.println("    <p>Đây là một trang web Java đơn giản với servlet.</p>");
            out.println("    <p><a href=\"index.jsp\">Quay lại trang chủ</a></p>");
            out.println("  </div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    private String escapeHtml(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
}
