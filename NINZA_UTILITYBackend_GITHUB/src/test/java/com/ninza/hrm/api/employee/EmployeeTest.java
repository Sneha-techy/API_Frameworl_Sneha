package com.ninza.hrm.api.employee;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.pojoclass.BASEAPIClass;
import com.ninza.hrm.api.pojoclass.DataBaseUtility;
import com.ninza.hrm.api.pojoclass.FileUtility;
import com.ninza.hrm.api.pojoclass.JavaUtility;
import com.ninza.hrm.api.pojpclasses.Employee;
import com.ninza.hrm.api.pojpclasses.EmployeePOJO;
import com.ninza.hrm.api.pojpclasses.ProjectPOjo;
import com.ninza.hrm.contacts.endpoint.IEndPoint;

import groovy.transform.ASTTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class EmployeeTest extends BASEAPIClass{
	
@Test
public void addEmployeeTest() throws Throwable {
	
	//create an object to pojo class
	
		
		String BaseUri = fLib.getDataFromPropertiesFile("BaseUri");
		
		String projectName="Tashu_"+jLib.getRandomNumber();
		String userName="user_"+jLib.getRandomNumber();
		String empName="emp_"+jLib.getRandomNumber();
		
		//API-1==>add  a Project inside the server
		ProjectPOjo pObj=new ProjectPOjo(projectName,"Sneha", 0, "Created");
		
		Response resp = given()
		.contentType(ContentType.JSON)
		.body(pObj)
		.when().post(BaseUri+IEndPoint.ADD_Proj);
		resp.then()
		.assertThat().statusCode(201)
		.and()
		.assertThat().body("msg",Matchers.equalTo("Successfully Added"))
		.log().all();
		
		
		 
		 //API-2 add employee to same  Project
		 Employee empObj=new Employee("Architect","24/04/1983","sneha.24112024@gmail.com",
				 empName,12,"1111111111",projectName,"ROLE_EMPLOYEE",userName);
		 Response resp1 = given()
					.contentType(ContentType.JSON)
					.body(pObj)
					.when().post(BaseUri+IEndPoint.ADD_Emp);
					resp1.then().contentType(ContentType.JSON)
					.assertThat().statusCode(201)
					.assertThat()
					.and()
					.time(Matchers.lessThan(3000L));
					resp1.then().log().all();
					//verify employee name in database
//					dLib.connectionToDB();
//					   boolean flag = dLib.executeQueryVerifyAndGetData("select * from employee",11,userName);
//					   Assert.assertTrue(flag, "Project in DB is not verified");
//					   		
//				   		Assert.assertTrue(flag,"Project in Db is not verified");
//				   		dLib.closeDbConnection();
		}
	
@Test
public void addEmployeeWithOutEmailTest() throws Throwable {
	
	//create an object to pojo class
	String BaseUri = fLib.getDataFromPropertiesFile("BaseUri");
		String projectName="Tashu_"+jLib.getRandomNumber();
		String userName="user_"+jLib.getRandomNumber();
		String empName="emp_"+jLib.getRandomNumber();
		
		System.out.println(projectName);
		//API-1==>add  a Project inside the server
		ProjectPOjo pObj=new ProjectPOjo(projectName,"Sneha", 0, "Created");
		
		Response resp = given()
		.contentType(ContentType.JSON)
		.body(pObj)
		.when().post(BaseUri+IEndPoint.ADD_Proj);
		resp.then()
		.assertThat().statusCode(201)
		.and()
		.assertThat().body("msg",Matchers.equalTo("Successfully Added"))
		.log().all();
		
		
		 
		 //API-2 add employee to same  Project
		Employee empObj=new Employee("Architect","24/04/1983"," ",
				 empName,12,"1111111111",projectName,"ROLE_EMPLOYEE",userName);

		 Response resp1 = given()
					.contentType(ContentType.JSON)
					.body(pObj)
					.when().post(BaseUri+IEndPoint.ADD_Emp);
					resp1.then().contentType(ContentType.JSON)
					.assertThat().statusCode(500)
				
					.log().all();
					
		}
	


}

