package mock;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class createAuth {
	public String token="";
	public int  id;
	@Test
	public void createToken() {
		String str="{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}";
		Response resp = given()
		.contentType(ContentType.JSON)
		.body(str)
		.when()
		.post("https://restful-booker.herokuapp.com/auth");
		resp.then().log().all();
		 String token = resp.jsonPath().getString("token");
		System.out.println(token);
		resp.then().log().all();
		resp.then().statusCode(200).statusLine("HTTP/1.1 200 OK");
	}
	@Test
	public void createBooking() {

		String str="{\r\n"
				+ "    \"firstname\" : \"Jim\",\r\n"
				+ "    \"lastname\" : \"Brown\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}";
		Response resp = given()
		.contentType(ContentType.JSON)
		.body(str)
		.when()
		.post("https://restful-booker.herokuapp.com/booking");
		resp.then().log().all();
		 id = resp.jsonPath().getInt("bookingid");
		System.out.println(id);
		resp.then().log().all();
		resp.then().statusCode(200).statusLine("HTTP/1.1 200 OK");
	}
	@Test
	public void updateBooking() {
		System.out.println(token);
		System.out.println(id);

		String str="{\r\n"
				+ "    \"firstname\" : \"James\",\r\n"
				+ "    \"lastname\" : \"Brown\"\r\n"
				+ "}";
		Response resp = given().cookie("token",token).log().all()
		
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(str)
		.when()
		.patch("https://restful-booker.herokuapp.com/booking/"+id);
		resp.body();
		resp.then().log().all().statusCode(200).statusLine("HTTP/1.1 200 OK");
	}

	@Test
	public void deleteBooking() {

		
		Response resp = given().cookie("token",token).log().all()
		
		.contentType(ContentType.JSON)
		//.accept(ContentType.JSON)

		.when()
		.delete("https://restful-booker.herokuapp.com/booking/"+id);
		resp.body();
		resp.then().log().all().statusCode(200).statusLine("HTTP/1.1 200 OK");
	}
	}
	
		