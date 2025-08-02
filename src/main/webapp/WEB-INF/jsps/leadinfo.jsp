<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Lead Info's</title>
</head>
<body bgcolor="skyblue">
<h2>Lead Info's</h2>
<form action="savecontact" method="post">
<pre>

		 <input type="hidden" name="id" value="${lead.id}">

First name:<input type="text" name="firstName" value="${lead.firstName}" />

Last name:<input type="text" name="lastName"  value="${lead.lastName}"/>

Email-Id:<input type="text" name="emailId"  value="${lead.emailId}"/>

Mobile:<input type="text" name="mobileNo"  value="${lead.mobileNo}"/>

<input type="submit" value="Convert"/>

</pre>


</form>

</body>
</html>