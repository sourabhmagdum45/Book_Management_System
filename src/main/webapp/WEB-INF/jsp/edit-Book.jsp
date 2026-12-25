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
        <form action="/save-Book" method="post">
          <div class="form-group">
                <label for="id">Book id:</label>
                <input type="text" id="id" name="bno" value="${books.bno}" required>
            </div>
            <div class="form-group">
                <label for="firstName">Book Name:</label>
                <input type="text" id="firstName" name="bname" value="${books.bname}" required>
            </div>
            <div class="form-group">
                <label for="Email">Author:</label>
                <input type="text" id="email" name="bauthor" value="${books.bauthor}" required>
            </div>
            <div class="form-group">
                <label for="phone">Quantity:</label>
                <input type="text" id="phone" name="quantity" value="${books.quantity}" required>
            </div>
          
            
            <div class="form-group">
                <button type="submit">Register</button>
            </div>
        </form>
    </div>
</body>
</html>
