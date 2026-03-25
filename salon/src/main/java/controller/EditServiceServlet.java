package controller;

import dao.ServiceDAO;
import domain.Service;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/editservice")
public class EditServiceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Long id = Long.parseLong(request.getParameter("id"));

        ServiceDAO dao = new ServiceDAO();

          Service serviceEdit = null;
        for (Service s : dao.findAll()) {
            if (s.getId().equals(id)) {
                serviceEdit = s;
                break;
            }
        }

        request.setAttribute("serviceEdit", serviceEdit);

        request.getRequestDispatcher("/views/editservice.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        int duration = Integer.parseInt(request.getParameter("duration"));

        Service s = new Service(id, name, price, duration);

        ServiceDAO dao = new ServiceDAO();
        dao.update(s);

        response.sendRedirect("services");
    }
}