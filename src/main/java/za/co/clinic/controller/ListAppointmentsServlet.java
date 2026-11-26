package za.co.clinic.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import za.co.clinic.dao.AppointmentDAO;

import java.io.IOException;
import java.sql.SQLException;

/** Controller for retrieving appointments and forwarding them to the JSP view. */
@WebServlet("/appointments")
public class ListAppointmentsServlet extends HttpServlet {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("appointments", appointmentDAO.getAllAppointments());
            request.getRequestDispatcher("/appointments.jsp").forward(request, response);
        } catch (SQLException ex) {
            throw new ServletException("Unable to retrieve appointments. Check database configuration.", ex);
        }
    }
}
