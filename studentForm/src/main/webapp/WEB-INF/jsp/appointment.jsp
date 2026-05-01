<%--
  Created by IntelliJ IDEA.
  User: MilanBhadarka
  Date: 13-03-2026
  Time: 14:07
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Patient Appointment Registration</title>
</head>
<body>
<h1>Patient Appoinment Regisration</h1>
<form method="post" action="addappointment">
    <p>
        Name: <input type="text" name="patientName" />
    </p>
    <p>
        Contact No.: <input type="text" name="patientContact" />
    </p>
    <input type="submit" value="Submit" />
</form>
</body>
</html>
