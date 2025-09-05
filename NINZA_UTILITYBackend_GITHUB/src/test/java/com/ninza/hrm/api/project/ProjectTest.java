package com.ninza.hrm.api.project;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.pojoclass.BASEAPIClass;
import com.ninza.hrm.api.pojoclass.DataBaseUtility;
import com.ninza.hrm.api.pojoclass.FileUtility;
import com.ninza.hrm.api.pojoclass.JavaUtility;
import com.ninza.hrm.api.pojpclasses.ProjectPOjo;
import com.ninza.hrm.contacts.endpoint.IEndPoint;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class ProjectTest extends BASEAPIClass {
	
	ProjectPOjo pObj;
	
@Test
public void addSingleProjectWithCreateTest() throws Throwable {
	
    String BaseUri = fLib.getDataFromPropertiesFile("BaseUri");
	String expSuchMsg="Successfully Added";
    String projectName="Tashu_"+jLib.getRandomNumber();
	
	 pObj=new ProjectPOjo(projectName, "Sneha", 0, "Created");
	
	Response resp = given()
	.contentType(ContentType.JSON)
	.body(pObj)
	.when().post(BaseUri+IEndPoint.ADD_Proj);
	resp.then()
	.assertThat().statusCode(201)
	.assertThat().time(Matchers.lessThan(3000L))
	.assertThat().contentType(ContentType.JSON)
	.log().all();
   String actMsg = resp.jsonPath().get("msg");
   Assert.assertEquals(expSuchMsg, actMsg);
  
   
   //verify the project Name in Db layer
   dLib.connectionToDB();
   boolean flag = dLib.executeQueryVerifyAndGetData("select * from project",4,projectName);
   Assert.assertTrue(flag, "Project in DB is not verified");
   	dLib.closeDbConnection();
}
@Test(dependsOnMethods ="addSingleProjectWithCreateTest")
public void createDuplicateProjectTest() throws Throwable {
	String BaseUri = fLib.getDataFromPropertiesFile("BaseUri");
	given()
	.contentType(ContentType.JSON)
	.body(pObj)
	.when().post(BaseUri+IEndPoint.ADD_Proj)
	.then()
	.assertThat().statusCode(409)
	.assertThat().time(Matchers.lessThan(3000L))
	.assertThat().contentType(ContentType.JSON)
	.log().all();
}
}


