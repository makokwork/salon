package controller;

import dao.MasterDAO;
import domain.Master;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editmaster")
public class EditMasterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long id = Long.parseLong(request.getParameter("id"));

        MasterDAO dao = new MasterDAO();

        Master masterEdit = null;
        for (Master m : dao.findAll()) {
            if (m.getId().equals(id)) {
                masterEdit = m;
                break;
            }
        }

        request.setAttribute("masterEdit", masterEdit);

        request.getRequestDispatcher("/views/editmaster.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        String position = request.getParameter("position");
        String phone = request.getParameter("phone");

        Master m = new Master(id, name, position, phone);

        MasterDAO dao = new MasterDAO();
        dao.update(m);

        response.sendRedirect("masters");
    }
}