<!DOCTYPE html>
<html>
<head>
<title>Patient Registration</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">
<h2>Patient Registration</h2>

<form action="RegisterServlet" method="post">
    <input type="text" name="name" placeholder="Enter Name" required>

    <input type="number" name="age" placeholder="Enter Age" required>

    <input type="text" name="gender" placeholder="Gender" required>

    <input type="text" name="phone" placeholder="Phone Number" required>

    <input type="email" name="email" placeholder="Email" required>

    <input type="password" name="password" placeholder="Password" required>
<button type="submit">Register</button>
</form>
</div>

</body>
</html>