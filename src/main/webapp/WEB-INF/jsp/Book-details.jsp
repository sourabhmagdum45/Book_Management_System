<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>      
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
  <style>
        .container {
            width: 80%;
            margin: auto;
            border: 1px solid #ccc;
            padding: 20px;
            border-radius: 10px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #f2f2f2;
        }
         .back-link {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .back-link:hover {
            background-color: #45a049;
    </style>
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
        .pagination {
            display: inline-block;
            margin: 20px 0;
        }
        .pagination a {
            float: left;
            padding: 8px 16px;
            text-decoration: none;
            border: 1px solid #ddd;
            margin: 0 4px;
            color: black;
        }
        .pagination a.active {
            background-color: #4CAF50;
            color: white;
        }
        .pagination a:hover:not(.active) {
            background-color: #ddd;
        }
    </style>


<body>
	 <div class="container">
        <h2>Book Details</h2>
        <c:if test="${not empty errorMessage}">
    <p style="color:red; font-weight:bold;">
        ${errorMessage}
    </p>
</c:if>
<c:if test="${not empty successMessage}">
      <p style="color:green; font-weight:bold;">
        ${successMessage}
    </p>
</c:if>
        <form action="${pageContext.request.contextPath}/searchBook"
      method="get">

    <label>Search Book By Author:</label>

    <input type="text"
           name="bauthor"
           placeholder="Enter Author Name"
           required>

    <button type="submit">Search</button>

</form>

<br>
        <table>
         <tr>
         <th>Id</th>
        	<th> Name</th>
        	<th>Author</th> 
        	<th>Quantity</th> 
        	<th>Update</th>
        	<th>Delete</th>
        	
        </tr>
       
       <c:forEach items="${bookList}" var="books">
        <tr>
        	<td>${books.bno }</td>
        	<td>${books.bname }</td>
        	<td>${books.bauthor }</td>
        	<td>${books.quantity }</td>
        	<td><a href="/updateBook/${books.bno}"class="back-link">Update</a>
        	<td><a href="/deleteBook/${books.bno}"class="back-link">Delete</a>
        
        </tr>
      </c:forEach>
        </table>
       
        <div>  <a href="/add-Book" class="back-link">Register Form</a></div>
    </div>
    
   
       
</body>
</html>