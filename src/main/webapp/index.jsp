<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clinic | New appointment</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles.css">
</head>
<body>
<header class="topbar"><div class="brand">CARE<span>POINT</span> <small>Clinic appointments</small></div>
<nav><a class="active" href="${pageContext.request.contextPath}/">New appointment</a>
<a href="${pageContext.request.contextPath}/appointments">View appointments</a></nav></header>
<main class="container">
    <p class="eyebrow">RECEPTION DESK / APPOINTMENTS</p>
    <h1>Book an appointment</h1>
    <p class="intro">Capture the patient's details below to add a booking to the clinic schedule.</p>
    <form class="panel" action="${pageContext.request.contextPath}/add-appointment" method="post">
        <h2>Patient details</h2>
        <div class="grid">
            <label>First name <input type="text" name="patientName" maxlength="100" required></label>
            <label>Surname <input type="text" name="patientSurname" maxlength="100" required></label>
            <label>Contact number <input type="tel" name="patientPhone" maxlength="25" required></label>
            <label>Appointment date <input type="date" name="appointmentDate" required></label>
            <label>Appointment time <input type="time" name="appointmentTime" required></label>
            <label class="wide">Reason for visit <textarea name="reason" maxlength="255" rows="3" required></textarea></label>
        </div>
        <div class="actions"><button type="reset" class="secondary">Clear form</button><button type="submit">Save appointment →</button></div>
    </form>
    <p class="privacy">Patient information must be handled confidentially and accessed only by authorised staff.</p>
</main>
</body>
</html>
