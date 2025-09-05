package com.ninza.hrm.api.pojoclass;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;


public class BASEAPIClass {
	
	public JavaUtility jLib=new JavaUtility();
	public FileUtility fLib=new FileUtility();
	public DataBaseUtility dLib=new DataBaseUtility();
	public static RequestSpecification specReqObj;
	public static ResponseSpecification specResObj;
	
	@BeforeSuite
	public void configBS() throws Throwable {
		dLib.connectionToDB();
		System.out.println("===========Connect to DB===========");
		RequestSpecBuilder builder=new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
		builder.setBaseUri(fLib.getDataFromPropertiesFile("Baseuri"));
		specReqObj=builder.build();
		
		ResponseSpecBuilder resBuilder=new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specResObj=resBuilder.build();
	}
		@AfterSuite
		public void configAS() throws Throwable {
			dLib.closeDbConnection();
		}
		
	}
	
		
	
	
	

