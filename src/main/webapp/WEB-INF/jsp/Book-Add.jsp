<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%@ taglib prefix="form"
    uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Form</title>
    <link rel="stylesheet" href="styles.css">

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 40px 16px;
            font-family: 'Segoe UI', Arial, sans-serif;
            background: linear-gradient(135deg, #eef4ff, #f8fafc);
            color: #1e293b;
            min-height: 100vh;
        }

        .container {
            width: 100%;
            max-width: 520px;
            margin: 40px auto;
            padding: 36px;
            background-color: #ffffff;
            border-radius: 14px;
            box-shadow: 0 12px 35px rgba(15, 23, 42, 0.10);
            border: 1px solid #e2e8f0;
        }

        h2 {
            margin: 0 0 30px;
            padding-bottom: 18px;
            font-size: 26px;
            font-weight: 700;
            color: #1e40af;
            text-align: center;
            border-bottom: 1px solid #e2e8f0;
        }

        .form-group {
            margin-bottom: 22px;
        }

        .form-group label {
            display: block;
            margin-bottom: 9px;
            font-size: 14px;
            font-weight: 600;
            color: #334155;
        }

        .form-group input {
            display: block;
            width: 100%;
            padding: 12px 14px;
            font-size: 15px;
            color: #0f172a;
            background-color: #ffffff;
            border: 1px solid #cbd5e1;
            border-radius: 8px;
            outline: none;
            transition: border-color 0.2s, box-shadow 0.2s;
        }

        .form-group input:focus {
            border-color: #2563eb;
            box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.12);
        }

        .form-group input:hover {
            border-color: #94a3b8;
        }

        .form-group span {
            display: block;
            margin-top: 7px;
            font-size: 13px;
            font-weight: 500;
        }

        button[type="submit"] {
            width: 100%;
            padding: 13px 20px;
            margin-top: 8px;
            background-color: #2563eb;
            border: none;
            border-radius: 8px;
            color: #ffffff;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: background-color 0.2s, transform 0.2s;
        }

        button[type="submit"]:hover {
            background-color: #1d4ed8;
            transform: translateY(-1px);
        }

        button[type="submit"]:active {
            transform: translateY(0);
        }

        button[type="submit"]:focus-visible {
            outline: 3px solid #93c5fd;
            outline-offset: 3px;
        }

        @media (max-width: 600px) {
            body {
                padding: 16px;
            }

            .container {
                margin: 16px auto;
                padding: 24px 20px;
            }

            h2 {
                font-size: 22px;
            }
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Registration Form</h2>
     <c:if test="${not empty errorMessage}">
    <p style="color:red; font-weight:bold;">
        ${errorMessage}
    </p>
</c:if>

    <form:form
        action="${pageContext.request.contextPath}/save-Book"
        method="post"
        modelAttribute="books">

        <div class="form-group">
            <label>Book Name:</label>
            <form:input path="bno"/>
            <form:errors path="bno" cssStyle="color:red"/>
        </div>

        <div class="form-group">
            <label>Book Name:</label>
            <form:input path="bname"/>
            <form:errors path="bname" cssStyle="color:red"/>
        </div>

        <div class="form-group">
            <label>Book Author:</label>
            <form:input path="bauthor"/>
            <form:errors path="bauthor" cssStyle="color:red"/>
        </div>

        <div class="form-group">
            <label>Quantity:</label>
            <form:input path="quantity" type="number"/>
            <form:errors path="quantity" cssStyle="color:red"/>
        </div>

        <div class="form-group">
            <button type="submit">Register</button>
        </div>

    </form:form>

</div>

</body>
</html>