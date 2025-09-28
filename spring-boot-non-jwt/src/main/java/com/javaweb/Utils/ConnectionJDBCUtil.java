package com.javaweb.Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.springframework.stereotype.Repository;
public class ConnectionJDBCUtil {
	static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/estatebasic";
    static final String USER = "root";
    static final String PASS = "dat180105";
    public static  Connection getConnection() {
    	Connection conn = null;
    	try {
    		conn = DriverManager.getConnection(DB_URL, USER, PASS);
    		return conn;
    	}
    	catch(SQLException e) {
    		e.printStackTrace();
    	}
    	return conn;
    }
}  
