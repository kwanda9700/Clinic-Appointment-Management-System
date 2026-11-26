<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,za.co.clinic.model.Appointment,za.co.clinic.dao.AppointmentDAO,jakarta.servlet.ServletException" %>
<%
    List<Appointment> appointments = (List<Appointment>) request.getAttribute("appointments");
    if (appointments == null) {
        try {
            appointments = new AppointmentDAO().getAllAppointments(); // executes the SELECT query
        } catch (java.sql.SQLException ex) {
            throw new ServletException("Unable to retrieve appointments.", ex);
        }
    }
    // Output is escaped below to prevent user-supplied text being interpreted as HTML.
    java.util.function.Function<String, String> esc = value -> value == null ? "" :
        value.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
             .replace("\"", "&quot;").replace("'", "&#x27;");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinic | Appointments</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
<header class="topbar"><div class="brand">CARE<span>POINT</span> <small>Clinic appointments</small></div>
<nav><a href="${pageContext.request.contextPath}/">New appointment</a>
<a class="active" href="${pageContext.request.contextPath}/appointments">View appointments</a></nav></header>
<main class="container">
    <p class="eyebrow">RECEPTION DESK / SCHEDULE</p>
    <h1>Booked appointments</h1>
    <p class="intro">Appointments are retrieved from the clinic database and listed by date and time.</p>
    <% if ("1".equals(request.getParameter("added"))) { %>
        <p class="success">Appointment saved successfully.</p>
    <% } %>
    <section class="panel table-panel">
        <div class="table-heading"><h2>Appointment register</h2><span class="count"><%= appointments.size() %> records</span></div>
        <div class="table-wrap"><table>
            <thead><tr><th>ID</th><th>Patient</th><th>Contact</th><th>Date</th><th>Time</th><th>Reason</th></tr></thead>
            <tbody>
            <% for (Appointment a : appointments) { %>
                <tr>
                    <td>#<%= a.getAppointmentId() %></td>
                    <td><strong><%= esc.apply(a.getPatientName()) %> <%= esc.apply(a.getPatientSurname()) %></strong></td>
                    <td><%= esc.apply(a.getPatientPhone()) %></td>
                    <td><%= a.getAppointmentDate() %></td>
                    <td><%= a.getAppointmentTime() %></td>
                    <td><%= esc.apply(a.getReason()) %></td>
                </tr>
            <% } %>
            <% if (appointments.isEmpty()) { %><tr><td colspan="6" class="empty">No appointments have been captured yet.</td></tr><% } %>
            </tbody>
        </table></div>
        <div class="actions"><a class="button-link" href="${pageContext.request.contextPath}/">＋ Add appointment</a></div>
    </section>
</main>
</body>
</html>
