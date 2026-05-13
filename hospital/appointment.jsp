<!DOCTYPE html>
<html>
<head>
<title>Appointment</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
<h2>Book Appointment</h2>

<form action="AppointmentServlet" method="post">

<input type="text" name="patient_name" placeholder="Patient Name" required>

<input type="text" name="doctor_name" placeholder="Doctor Name" required>

<input type="date" name="appointment_date" required>

<button type="submit">Book</button>

</form>
</div>

</body>
</html>