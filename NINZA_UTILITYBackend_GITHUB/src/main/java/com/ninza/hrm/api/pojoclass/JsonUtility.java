package com.ninza.hrm.api.pojoclass;

import java.util.List;

import com.aventstack.extentreports.gherkin.model.Given;
import com.aventstack.extentreports.gherkin.model.When;
import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

/**
 * @author sneha
 * 
 */
public class JsonUtility {
	 FileUtility fLib=new FileUtility();
/**
 * get Jsondata from based on json comlex xpath
 * 
 */
	public String getDataOnJsonPath(Response resp, String jsonXpath) {
		List<Object>list=JsonPath.read(resp.asString(), jsonXpath);
		return list.get(0).toString();
}
	/**
	 * get the xmldata from based on xml complex xpath
	 * 
	 */
	public String getDataXpathPath(Response resp,String xmlXpath) {
		return resp.xmlPath().getString(xmlXpath);
	}
	
	public boolean VerifyDataONJsonPath(Response resp, String jsonXpath,String expectedData) {
		List<String>list=JsonPath.read(resp.asString(),jsonXpath);
		boolean flag=false;
		for(String str:list) {
			if (str.equals(expectedData)) {
				System.out.println(expectedData +"is available==PASS");
			    flag=true;
		}
	}
		if(flag==false) {
			System.out.println(expectedData +"is  not available==Fail");
		}
		return flag;
	}
	public String getAcessToken() throws Throwable {
		
	              Response resp = given()
				.formParam("client-id",fLib.getDataFromPropertiesFile("ClinetID"))
				.formParam("client secret",fLib.getDataFromPropertiesFile("ClientSecret"))
				.formParam("grant_type","client_credentials")
			    .when()
				.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
				resp.then().log().all();
				//capture data from the response
				String token =resp.jsonPath().getString("acess_token");
				return token;
	}
	
}
