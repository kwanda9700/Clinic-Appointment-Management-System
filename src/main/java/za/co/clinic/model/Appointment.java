package za.co.clinic.model;

import java.sql.Date;
import java.sql.Time;

/** Model object representing one clinic appointment. */
public class Appointment {
    private int appointmentId;
    private String patientName;
    private String patientSurname;
    private String patientPhone;
    private Date appointmentDate;
    private Time appointmentTime;
    private String reason;

    public Appointment() { }

    public Appointment(String patientName, String patientSurname, String patientPhone,
                       Date appointmentDate, Time appointmentTime, String reason) {
        this.patientName = patientName;
        this.patientSurname = patientSurname;
        this.patientPhone = patientPhone;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = reason;
    }

    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getPatientSurname() { return patientSurname; }
    public void setPatientSurname(String patientSurname) { this.patientSurname = patientSurname; }
    public String getPatientPhone() { return patientPhone; }
    public void setPatientPhone(String patientPhone) { this.patientPhone = patientPhone; }
    public Date getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(Date appointmentDate) { this.appointmentDate = appointmentDate; }
    public Time getAppointmentTime() { return appointmentTime; }
    public void setAppointmentTime(Time appointmentTime) { this.appointmentTime = appointmentTime; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
