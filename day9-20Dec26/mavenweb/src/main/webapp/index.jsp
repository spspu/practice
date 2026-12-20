<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home Page</title>
</head>
<body>
    <h2>Enter Details: </h2>
    <form action="greet" method="post">
        <label>Name:</label>
        <input type="text" name="username" required/>
        <input type="submit" value="Submit"/>
    </form>
</body>
</html>