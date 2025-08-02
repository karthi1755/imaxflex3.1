<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>List of Leads</title>
</head>

<body>

<h2>List of leads</h2>
<table>
<tr>
<th>First Name</th>
<th>Last Name</th>
<th>Email ID </th>
<th>Mobile No </th>
</tr>

<c:forEach var="leads" items="${leads}" >

<tr>
<td>${leads.firstName}</td>
<td>${leads.lastName}</td>
<td>${leads.emailId}</td>
<td>${leads.mobileNo}</td>



</tr><input type="submit" value="Convert"/>

</c:forEach>

</table>
</body>
</html>