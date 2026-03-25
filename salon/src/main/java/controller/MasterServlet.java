package controller;

import dao.MasterDAO;
import domain.Master;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/masters")
public class MasterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MasterDAO dao = new MasterDAO();

        request.setAttribute("masters", dao.findAll());

        request.getRequestDispatcher("/views/masters.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MasterDAO dao = new MasterDAO();

        String name = request.getParameter("name");
        String position = request.getParameter("position");
        String phone = request.getParameter("phone");

        Master master = new Master(null, name, position, phone);

        dao.insert(master);

        doGet(request, response);
    }
}