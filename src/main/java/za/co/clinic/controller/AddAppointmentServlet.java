package za.co.clinic.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import za.co.clinic.dao.AppointmentDAO;
import za.co.clinic.model.Appointment;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.sql.SQLException;

/** Controller that validates a submitted form and asks the DAO to save it. */
@WebServlet("/add-appointment")
public class AddAppointmentServlet extends HttpServlet {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = clean(request.getParameter("patientName"));
        String surname = clean(request.getParameter("patientSurname"));
        String phone = clean(request.getParameter("patientPhone"));
        String date = clean(request.getParameter("appointmentDate"));
        String time = clean(request.getParameter("appointmentTime"));
        String reason = clean(request.getParameter("reason"));

        if (name.isEmpty() || surname.isEmpty() || phone.isEmpty()
                || date.isEmpty() || time.isEmpty() || reason.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "All fields are required. Please return to the form and try again.");
            return;
        }

        try {
            Appointment appointment = new Appointment(name, surname, phone,
                    Date.valueOf(date), Time.valueOf(time.length() == 5 ? time + ":00" : time), reason);
            appointmentDAO.addAppointment(appointment);
            response.sendRedirect(request.getContextPath() + "/appointments?added=1");
        } catch (IllegalArgumentException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid date or time. Please use the form controls and try again.");
        } catch (SQLException ex) {
            throw new ServletException("Unable to save appointment. Check database configuration.", ex);
        }
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
