<!DOCTYPE html>
<html>
<head><title>Student Attendance</title></head>
<body>
<h2>Enter Attendance Details</h2>
<form action="AttendanceServlet" method="post">
    Student ID: <input type="text" name="studentId"><br><br>
    Name: <input type="text" name="name"><br><br>
    Present Days: <input type="number" name="presentDays"><br><br>
    <input type="submit" value="Save Attendance">
</form>
</body>
</html>