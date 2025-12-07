package com.voting.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButils {
private static Connection connection;
	
	public static Connection getConnection(String url,String usr,String pass) throws SQLException{
		connection = DriverManager.getConnection(url,usr,pass);
		if(connection==null) {
			System.out.println("Connection Failed");
			return null;
		}
		System.out.println("Connection Success");
		return connection;
	}
}
