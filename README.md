
# Clinic Appointment Management System

A Java-based web application designed to manage clinic appointments. The system allows reception staff to capture patient information, book appointments, and view scheduled appointments stored in a MySQL database.

The project demonstrates Java web development, Model-View-Controller (MVC) architecture, JDBC database connectivity, Jakarta Servlets, JSP, SQL operations, and Maven project management.

## Project Overview

The Clinic Appointment Management System provides a simple interface for managing patient appointments.

Users can capture patient details, select appointment dates and times, specify the reason for a visit, and save bookings to a MySQL database.

The application retrieves stored appointments and displays them in an organised appointment register.

It also implements database-level restrictions to prevent multiple appointments from being booked for the same date and time.

## Features

- Book new clinic appointments.
- Capture patient first name and surname.
- Capture patient contact information.
- Select appointment dates and times.
- Record the reason for each appointment.
- Save appointment records to MySQL.
- Retrieve and display all booked appointments.
- Automatically generate appointment IDs.
- Prevent duplicate appointment date and time slots.
- Validate required form fields.
- Handle invalid date and time inputs.
- Display appointment records in a structured table.
- Support appointment updates and deletion through the DAO layer.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Jakarta Servlets 6.0 | Request handling and application controllers |
| JSP | Dynamic web page rendering |
| HTML5 | Web page structure |
| CSS3 | User interface styling |
| JDBC | Database connectivity |
| MySQL | Relational database management |
| MySQL Connector/J 9.4.0 | MySQL JDBC driver |
| Maven | Dependency management and project building |
| Apache Tomcat 10.1+ | Web application server |
| Apache NetBeans | Development environment |

## Project Structure

```text
AppointmentManagementSystem/
│
├── database/
│   └── appointment_management.sql
│
├── src/
│   └── main/
│       ├── java/
│       │   └── za/
│       │       └── co/
│       │           └── clinic/
│       │               ├── controller/
│       │               │   ├── AddAppointmentServlet.java
│       │               │   └── ListAppointmentsServlet.java
│       │               │
│       │               ├── dao/
│       │               │   └── AppointmentDAO.java
│       │               │
│       │               ├── model/
│       │               │   └── Appointment.java
│       │               │
│       │               └── util/
│       │                   └── DatabaseConnection.java
│       │
│       └── webapp/
│           ├── index.jsp
│           ├── appointments.jsp
│           └── styles.css
│
├── pom.xml
└── README.md
```

## Requirements

Before running the application, ensure you have installed:

- JDK 17 or later.
- Apache NetBeans IDE.
- Apache Maven.
- MySQL Server or MariaDB.
- Apache Tomcat 10.1 or later.
- MySQL Workbench (optional).

**Important:** This project uses Jakarta Servlet 6.0, so Apache Tomcat 10.1 or later is required. Tomcat 9 is not compatible.

## Database Setup

### 1. Create the database

Locate the SQL script:

`database/appointment_management.sql`

Open MySQL Workbench and execute the script.

The script creates the following database:

`clinic_appointments`

It also creates the `appointments` table with the following fields:

| Field | Data Type | Description |
|---|---|---|
| appointment_id | INT | Unique appointment identifier |
| patient_name | VARCHAR(100) | Patient first name |
| patient_surname | VARCHAR(100) | Patient surname |
| patient_phone | VARCHAR(25) | Patient contact number |
| appointment_date | DATE | Appointment date |
| appointment_time | TIME | Appointment time |
| reason | VARCHAR(255) | Reason for the appointment |
| created_at | TIMESTAMP | Record creation timestamp |

### 2. Database Constraints

The database implements the following constraints:

- Primary key on `appointment_id`.
- Unique constraint on `appointment_date` and `appointment_time`.
- Automatic appointment ID generation.
- Automatic record creation timestamp.

The unique constraint prevents two appointments from being booked for the same date and time.

### 3. Configure Database Connectivity

The database connection is managed through:

`src/main/java/za/co/clinic/util/DatabaseConnection.java`

The application uses environment variables for database configuration.

| Environment Variable | Description |
|---|---|
| CLINIC_DB_URL | MySQL database connection URL |
| CLINIC_DB_USER | MySQL username |
| CLINIC_DB_PASSWORD | MySQL password |

Default database URL:

```text
jdbc:mysql://localhost:3306/clinic_appointments?useSSL=false&serverTimezone=UTC
```

For local development, configure the environment variables according to your MySQL installation.

For example:

```text
CLINIC_DB_USER=root
CLINIC_DB_PASSWORD=your_password
```

**Security:** Avoid hardcoding database credentials or committing sensitive configuration to public repositories.

## Application Architecture

The application follows the Model-View-Controller (MVC) architectural pattern.

### Model

**Appointment.java**

Represents an appointment and contains the patient information, appointment date, time, reason, and appointment ID.

### View

The application uses JSP pages to display the user interface.

| File | Description |
|---|---|
| index.jsp | Appointment booking form |
| appointments.jsp | Displays the appointment register |
| styles.css | Application styling and responsive layout |

### Controller

Jakarta Servlets handle incoming HTTP requests and coordinate application operations.

| Servlet | URL Mapping | Responsibility |
|---|---|---|
| AddAppointmentServlet | `/add-appointment` | Processes and saves new appointments |
| ListAppointmentsServlet | `/appointments` | Retrieves and displays appointments |

### Data Access Object (DAO)

**AppointmentDAO.java**

Handles database operations using JDBC and prepared SQL statements.

The DAO provides methods for:

- Adding appointments.
- Retrieving all appointments.
- Updating existing appointments.
- Deleting appointments.

### Database Utility

**DatabaseConnection.java**

Provides a centralised method for establishing connections to the MySQL database using JDBC.

## Running the Application

### Using Apache NetBeans

1. Extract the project ZIP file.
2. Open Apache NetBeans.
3. Select File → Open Project.
4. Navigate to the `AppointmentManagementSystem` directory.
5. Open the Maven project.
6. Allow Maven to resolve the dependencies.
7. Configure your MySQL database connection.
8. Ensure Apache Tomcat 10.1 or later is configured in NetBeans.
9. Clean and build the project.
10. Run the application using Tomcat.

### Using Maven

Navigate to the project directory containing `pom.xml`.

Build the application:

```bash
mvn clean package
```

The generated WAR file will be located at:

```text
target/AppointmentManagementSystem.war
```

Deploy the WAR file to Apache Tomcat 10.1 or later.

Start Tomcat and access:

`http://localhost:8080/AppointmentManagementSystem/`

## Application Workflow

The application follows this general workflow:

1. The user opens the appointment booking page.
2. Patient information is entered into the booking form.
3. The form submits the information using an HTTP POST request.
4. `AddAppointmentServlet` validates the submitted information.
5. `AppointmentDAO` executes an SQL INSERT statement.
6. The appointment is stored in the MySQL database.
7. The application redirects the user to the appointment register.
8. `ListAppointmentsServlet` retrieves the saved appointments.
9. `appointments.jsp` displays the appointment records.

## Future Improvements

Potential enhancements for the application include:

- Patient record management.
- Appointment editing through the web interface.
- Appointment cancellation functionality.
- Search and filtering of appointments.
- Appointment status tracking.
- Doctor and practitioner management.
- User authentication and role-based access control.
- Improved appointment conflict notifications.
- Automated appointment reminders through email or SMS.
- Dashboard displaying daily and upcoming appointments.

## Academic Context

Originally developed as part of:

**HSYD201-1: Systems Development 2A**

Summative Assessment 1.

---

Developed using Java 17, Jakarta Servlets, JSP, JDBC, MySQL and Maven.
