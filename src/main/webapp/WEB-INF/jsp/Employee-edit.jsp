<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registration Form</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
    <div class="container">
        <h2>Registration Form</h2>
        <form action="/save-emp1" method="post">
          <div class="form-group">
                <label for="id">Student id:</label>
                <input type="text" id="id" name="eid" value="${employee.eid}" required>
            </div>
            <div class="form-group">
                <label for="firstName">First Name:</label>
                <input type="text" id="firstName" name="ename" value="${employee.ename}" required>
            </div>
            <div class="form-group">
                <label for="Email">Email:</label>
                <input type="text" id="email" name="esal" value="${employee.esal}" required>
            </div>
            <div class="form-group">
                <label for="phone">Phone:</label>
                <input type="text" id="phone" name="city" value="${employee.city}" required>
            </div>
          
            
            <div class="form-group">
                <button type="submit">Register</button>
            </div>
        </form>
    </div>
</body>
</html>
