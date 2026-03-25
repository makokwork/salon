package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/services")
public class ServiceServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Список услуг</h2>");
        out.println("<ul>");
        out.println("<li>Стрижка - 1000 руб - 60 мин</li>");
        out.println("<li>Окрашивание - 2000 руб - 120 мин</li>");
        out.println("</ul>");
    }
}