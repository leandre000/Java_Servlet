<%--
  Created by IntelliJ IDEA.
  User: pc
  Date: 3/24/2025
  Time: 11:52 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Add new Student</h2>
<form action="addStudent"  method="post">
    Name : <input type="text" name="name">
    Age: <input type="number" name="age"><br>
    Email: <input type="text" name="email"><br>
    <input type="submit" value="Add Student">
</form>
</body>
</html>
