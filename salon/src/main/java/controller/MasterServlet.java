package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/masters")
public class MasterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Список мастеров</h2>");
        out.println("<ul>");
        out.println("<li>Иванов Иван - Парикмахер - 123456</li>");
        out.println("<li>Петров Петр - Барбер - 987654</li>");
        out.println("</ul>");
    }
}