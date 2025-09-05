package miscellinious;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

public class UploadImageBodyTest {
	@Test
	public void uploadImagewithBodyTest() {
		
		given()
		//.multiPart(new File("./img1.jpg"))
		.when().post("http://postman-echo.com/post")
		.then().log().all();
	}
}
