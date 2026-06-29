
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="viewForecast">
    Location:
    <input type="text" name="location"><br><br>
    Date:
    <input type="date" name="date"><br><br>
    <button type="Submit">Search Schedule</button>
</form>
</body>
</html>
