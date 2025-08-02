<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>List of Contacts</title>
</head>

<body>

<h2>List of Contacts</h2>
<table>
<tr>
<th>First Name</th>
<th>Last Name</th>
<th>Email ID </th>
<th>Mobile No </th>
</tr>


<c:forEach var="contacts" items="${contacts}">

<tr>
<td>${contacts.firstName}</td>
<td>${contacts.lastName}</td>
<td>${contacts.emailId}</td>
<td>${contacts.mobileNo}</td>

</tr>

</c:forEach>

</table>
</body>
</html>