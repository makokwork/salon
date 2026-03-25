package controller;

import dao.MasterDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/masters")
public class MasterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MasterDAO dao = new MasterDAO();

        request.setAttribute("masters", dao.findAll());

        request.getRequestDispatcher("/views/masters.jsp").forward(request, response);
    }
}