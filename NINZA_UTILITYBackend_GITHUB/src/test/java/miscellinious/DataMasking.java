package miscellinious;

import org.testng.annotations.Test;

import com.ninza.hrm.api.pojpclasses.ProjectPOjo;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class DataMasking {
@Test
public void dataMasking() {

	ProjectPOjo  p=new ProjectPOjo("Ssneh123","Sneha",0,"Created");
	given()
	.config(RestAssured.config.logConfig(LogConfig.logConfig().blacklistHeader("Content-Type")))
	.body(p).contentType(ContentType.JSON)
	.when().post("http://49.249.28.218:8091/addProject")
	.then().log().all();
	
}
}
