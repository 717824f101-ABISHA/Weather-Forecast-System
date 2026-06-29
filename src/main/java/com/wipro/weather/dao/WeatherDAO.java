package com.wipro.weather.dao;

import java.sql.Connection;
import java.util.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
    Connection con;
	PreparedStatement ps;
	ResultSet rs;
	public String createForecast(WeatherBean weatherBean){
		con=DBUtil.getDBConnection();
		int records=0;
		try {
			ps=con.prepareStatement("INSERT INTO WEATHER_TB(REPORTID, LOCATION, R_DATE, HUMIDITY, TEMPERATURE, WIND, FORECAST) VALUES(?,?,?,?,?,?,?)");
			ps.setString(1,weatherBean.getReportId());
			ps.setString(2,weatherBean.getLocation());
			ps.setDate(3,new java.sql.Date(weatherBean.getDate().getTime()));
			ps.setInt(4,weatherBean.getHumidity());
			ps.setInt(5,weatherBean.getTemperature());
			ps.setString(6,weatherBean.getWind());
			ps.setString(7,weatherBean.getForecast());
			records=ps.executeUpdate();
			if(records>0) {
				return weatherBean.getReportId();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return "FAIL";
	}
	public WeatherBean	fetchForecast(String location, Date date) {
		con=DBUtil.getDBConnection();
		try {
			ps=con.prepareStatement("SELECT * FROM WEATHER_TB WHERE LOCATION=? AND R_DATE=?");
			ps.setString(1, location);
			ps.setDate(2, new java.sql.Date(date.getTime()));
			rs=ps.executeQuery();
			while(rs.next()) {
				WeatherBean weatherBean=new WeatherBean();
				weatherBean.setReportId(rs.getString(1));
				weatherBean.setLocation(rs.getString(2));
				weatherBean.setDate(rs.getDate(3));
				weatherBean.setHumidity(rs.getInt(4));
				weatherBean.setTemperature(rs.getInt(5));
				weatherBean.setWind(rs.getString(6));
				weatherBean.setForecast(rs.getString(7));
				return weatherBean;
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	public String generateReportID(String location,Date date) {
		con=DBUtil.getDBConnection();
		String ReportId="";
		int seq=0;
		try {
			ps=con.prepareStatement("SELECT WEATHER_SEQ.NEXTVAL FROM DUAL");
			rs=ps.executeQuery();
			if(rs.next()) {
				seq=rs.getInt(1);
			}
			DateFormat format=new SimpleDateFormat("yyyyMMdd");
			String temp=format.format(date);
			String loc=location.substring(0, 2).toUpperCase();
			ReportId=temp+loc+seq;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ReportId;
	}
	public boolean reportExists(String location,Date date) {
		con=DBUtil.getDBConnection();
	    if(fetchForecast(location,date)!=null) {
	    	return true;
	    }
	    return false;
	}


}
