<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ page import="com.wipro.weather.bean.WeatherBean" %>
<%
 WeatherBean weatherBean = (WeatherBean)request.getAttribute("weatherBean");
 String message = (String)request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forecast Details</title>
</head>
<body>

<% if(message != null){ %>
    <h3><%= message %></h3>
<% } %>

<% if(weatherBean != null){ %>
<table border="1">
<tr>
    <th>Location</th>
    <th>Date</th>
    <th>Humidity</th>
    <th>Temperature</th>
    <th>Wind</th>
    <th>Forecast</th>
</tr>

<tr>
    <td><%= weatherBean.getReportId() %></td>
    <td><%= weatherBean.getLocation() %></td>
    <td><%= weatherBean.getDate() %></td>
    <td><%= weatherBean.getHumidity() %></td>
    <td><%= weatherBean.getTemperature() %></td>
    <td><%= weatherBean.getWind() %></td>
    <td><%= weatherBean.getForecast() %></td>
</tr>
</table>
<% } %>

</body>
</html>

