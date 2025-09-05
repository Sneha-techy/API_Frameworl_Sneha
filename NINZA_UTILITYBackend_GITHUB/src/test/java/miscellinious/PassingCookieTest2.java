package miscellinious;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class PassingCookieTest2 {
@Test
public void passCookiesTNHeaderTest() {
	given().cookie("username", "sneha").log().all()
	.when().get("http://49.249.28.218:8091/project/NH_PROJ_1293")
	.then().log().all();
}
}

