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
    <input type="hidden" name="operation" value="newForecast">
    Location:
    <input type="text" name="location"><br><br>
    Date:
    <input type="date" name="date"><br><br>
    Humidity:
    <input type="text" name="humidity"><br><br>
    Temperature:
    <input type="text" name="temperature"><br><br>
     Wind:
    <input type="text" name="wind"><br><br>
     Forecast:
    <input type="text" name="forecast"><br><br>
    <button type="Submit">Add Schedule</button>

</form> 
</body>
</html>
