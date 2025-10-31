package com.sa.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DbHelp {
	static Connection conn=null;
	static {
		try {
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/deltajavaoct", "root", "admin");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Prods> prList(){
		List<Prods> li=new ArrayList<Prods>();
		try {
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery("select * from prods");
			while(rs.next()) {
				li.add(new Prods(rs.getInt(1), rs.getString(2), rs.getDouble(3)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
	
}
