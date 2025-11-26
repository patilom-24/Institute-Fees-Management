package com.om.dao;
import java.sql.*;
public class DB {
public static Connection getCon(){
	Connection con=null;
	try{
		Class.forName("org.postgresql.Driver");
		con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/feemaneg","postgres","2403");
	}catch(Exception ex){System.out.println(ex);}
	return con;
}
}
