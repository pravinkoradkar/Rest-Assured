package basics;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class CreateUser {
	
	@Test
	public void createUser()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.header("Content-Type", "application/json")
		
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"username\": \"pravinapi\",\r\n"
				+ "  \"firstName\": \"pravin\",\r\n"
				+ "  \"lastName\": \"koradkar\",\r\n"
				+ "  \"email\": \"pravin.koradkar@gmail.com\",\r\n"
				+ "  \"password\": \"Test@123994\",\r\n"
				+ "  \"phone\": \"9876510000\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}")
		
		.when()
		
		.post("user");
	
	String stringResponse= resp.asPrettyString();
	
	System.out.println(stringResponse);
	}
	
	@Test
	
	public void userInformation() {
	
	
	baseURI = "https://petstore.swagger.io/v2";

	Response respe = given()

					.when()

					.get("user/pravinapi");

	String strResp = respe.asPrettyString();

	System.out.println(strResp);
}
	
	@Test
	public void getData()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.when()
		
		.get("user/pravinapi")
		
		.then()
		
		.extract()
		
		.response();
	
	
	String ss = resp.asPrettyString();
		
	System.out.println(ss);
	
	
	}
	

	

}
