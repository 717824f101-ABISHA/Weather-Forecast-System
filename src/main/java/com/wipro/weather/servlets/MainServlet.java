package com.wipro.weather.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;
import com.wipro.weather.util.DBUtil;
import com.wipro.weather.util.InvalidInputException;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator admin = new Administrator();

	public MainServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String operation = request.getParameter("operation");

		if ("newForecast".equals(operation)) {
			String result = addForecast(request);

			if ("FAIL".equals(result)) {
				RequestDispatcher rd = request.getRequestDispatcher("error.html");
				rd.forward(request, response);
			} else {
				RequestDispatcher rd = request.getRequestDispatcher("success.html");
				rd.forward(request, response);
			}
		}

		else if ("viewForecast".equals(operation)) {
			WeatherBean weatherBean = viewForecast(request);

			if (weatherBean == null) {
				request.setAttribute("message",
						"No matching records exists! Please try again!");

				RequestDispatcher rd = request.getRequestDispatcher("displayForecast.jsp");
				rd.forward(request, response);
			} else {
				request.setAttribute("weatherBean", weatherBean);

				RequestDispatcher rd = request.getRequestDispatcher("displayForecast.jsp");
				rd.forward(request, response);
			}
		}
	}

	public String addForecast(HttpServletRequest request) {
		WeatherBean weatherBean = new WeatherBean();

		try {
			weatherBean.setLocation(request.getParameter("location"));

			String sdate = request.getParameter("date");
			DateFormat format = new SimpleDateFormat("yyyy-MM-dd");

			Date temp;
			try {
				temp = format.parse(sdate);
				weatherBean.setDate(temp);
			} catch (ParseException e) {
				e.printStackTrace();
			}

			int humidity = Integer.parseInt(request.getParameter("humidity"));
			weatherBean.setHumidity(humidity);

			int temperature = Integer.parseInt(request.getParameter("temperature"));
			weatherBean.setTemperature(temperature);

			weatherBean.setWind(request.getParameter("wind"));
			weatherBean.setForecast(request.getParameter("forecast"));

			return admin.addForecast(weatherBean);

		} catch (InvalidInputException e) {
			e.printStackTrace();
			return e.getMessage();
		}
	}

	public WeatherBean viewForecast(HttpServletRequest request) {
		String location = request.getParameter("location");

		String sdate = request.getParameter("date");
		DateFormat format = new SimpleDateFormat("yyyy-MM-dd");

		Date temp = null;

		try {
			temp = format.parse(sdate);
		} catch (ParseException e) {
			e.printStackTrace();
		}

		return admin.viewForecast(location, temp);
	}
}