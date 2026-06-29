package com.wipro.weather.service;

import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;

public class Administrator {
	WeatherDAO weatherdao=new WeatherDAO();
	public String addForecast(WeatherBean weatherBean) throws InvalidInputException {
	    weatherdao = new WeatherDAO();
	    Date current_Date = new Date();
	    if (weatherBean == null) {
	        throw new InvalidInputException();
	    }
	    if (weatherBean.getLocation() != null && 
	        weatherBean.getDate() != null && 
	        weatherBean.getLocation().length() >= 2 && 
	        weatherBean.getDate().after(current_Date)) {
	        
	        boolean check = weatherdao.reportExists(weatherBean.getLocation(), weatherBean.getDate());
	        if (check) {
	            return "Already Exists";
	        } else {
	            String ReportId = weatherdao.generateReportID(weatherBean.getLocation(), weatherBean.getDate());
	            weatherBean.setReportId(ReportId);
	            return weatherdao.createForecast(weatherBean);
	        }
	    } else {
	        throw new InvalidInputException();
	    }
	}
	public WeatherBean viewForecast(String location,Date date) {
		return weatherdao.fetchForecast(location, date);
	}
}
