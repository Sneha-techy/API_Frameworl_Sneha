package miscellinious;

import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

public class UploadImageTest2 {
	@Test
	public void uploadImagewithBodyTest() {
		
        
		File f=new File("./img1.jpg");
		given()
		.body(f)
		.when().post("http://postman-echo.com/post")
		.then().log().all();
	}
}
