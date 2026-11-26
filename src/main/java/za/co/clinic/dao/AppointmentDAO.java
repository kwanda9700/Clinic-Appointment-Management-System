package za.co.clinic.dao;

import za.co.clinic.model.Appointment;
import za.co.clinic.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Data-access layer: all SQL is kept outside the JSP views. */
public class AppointmentDAO {

    public int addAppointment(Appointment appointment) throws SQLException {
        String sql = "INSERT INTO appointments "
                + "(patient_name, patient_surname, patient_phone, appointment_date, appointment_time, reason) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, appointment.getPatientName());
            statement.setString(2, appointment.getPatientSurname());
            statement.setString(3, appointment.getPatientPhone());
            statement.setDate(4, appointment.getAppointmentDate());
            statement.setTime(5, appointment.getAppointmentTime());
            statement.setString(6, appointment.getReason());
            return statement.executeUpdate();
        }
    }

    public List<Appointment> getAllAppointments() throws SQLException {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT appointment_id, patient_name, patient_surname, patient_phone, "
                + "appointment_date, appointment_time, reason FROM appointments "
                + "ORDER BY appointment_date, appointment_time";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(results.getInt("appointment_id"));
                appointment.setPatientName(results.getString("patient_name"));
                appointment.setPatientSurname(results.getString("patient_surname"));
                appointment.setPatientPhone(results.getString("patient_phone"));
                appointment.setAppointmentDate(results.getDate("appointment_date"));
                appointment.setAppointmentTime(results.getTime("appointment_time"));
                appointment.setReason(results.getString("reason"));
                appointments.add(appointment);
            }
        }
        return appointments;
    }

    public boolean updateAppointment(Appointment appointment) throws SQLException {
        String sql = "UPDATE appointments SET patient_name=?, patient_surname=?, patient_phone=?, "
                + "appointment_date=?, appointment_time=?, reason=? WHERE appointment_id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, appointment.getPatientName());
            statement.setString(2, appointment.getPatientSurname());
            statement.setString(3, appointment.getPatientPhone());
            statement.setDate(4, appointment.getAppointmentDate());
            statement.setTime(5, appointment.getAppointmentTime());
            statement.setString(6, appointment.getReason());
            statement.setInt(7, appointment.getAppointmentId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteAppointment(int appointmentId) throws SQLException {
        String sql = "DELETE FROM appointments WHERE appointment_id=?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, appointmentId);
            return statement.executeUpdate() == 1;
        }
    }
}
