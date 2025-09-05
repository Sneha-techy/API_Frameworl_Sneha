package com.ninza.hrm.api.pojoclass;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {
	
	static Connection con=null;
	static ResultSet result=null;
	static FileUtility fLib=new FileUtility();
	//program
	public boolean executeQueryVerifyAndGetData(String query,int columnIndex,
			String expectedData) throws Throwable {
	boolean flag =false;
	result=con.createStatement().executeQuery(query);
while(result.next()) {
	if (result.getString(columnIndex).equals(expectedData)) {
		flag=true;
		break;
	}
}
if (flag) {
System.out.println(expectedData+"====>data verified in the base table");
return true;
}
else {
	System.out.println(expectedData+"====>data not verified in the base table");
	return false;
}
	}
	//program 1.0
	public void getDbconnection(String url,String username,String password)throws SQLException 
	{
		try {
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
	  con = DriverManager.getConnection(url, username, password);
	        }
		catch(Exception e) 
		{
	   
		}
	}
	//====for this ninza Project====
	public static void connectionToDB()throws Throwable 
	{
		Driver driver;
		try {
		 driver=new Driver();
		DriverManager.registerDriver(driver);
	  con = DriverManager.getConnection(fLib.getDataFromPropertiesFile("DBUrl"),
			  fLib.getDataFromPropertiesFile("DB_Username"),
			  fLib.getDataFromPropertiesFile("DB_Password"));
	        }
		catch(Exception e) 
		{
	   e.printStackTrace();
		}
	}
//=============================to disconnect
	public void closeDbConnection() throws SQLException 
	{
		con.close();
	}
//to execute select query
	public ResultSet executeSelectQuery(String query) throws Throwable
	{

		try {
	      Statement stat=con.createStatement();
	       result = stat.executeQuery(query);
		    }
		catch (Exception e)
	       {
			e.printStackTrace();
		    }
	     return result;
	}
	
	public int executeNonselectQueru(String query)
	{
		int result=0;
		try {
			Statement stat=con.createStatement();
			result = stat.executeUpdate(query);
	         }
	catch (Exception e)
	   {
		
	    }
		 return result;
	}
	}

		
		
