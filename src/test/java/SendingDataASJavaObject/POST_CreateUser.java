package SendingDataASJavaObject;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class POST_CreateUser {
	
//	@Test
	
	public void createUser()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.header("Content-Type", "application/json")
		
		.body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"username\": \"userevening\",\r\n"
				+ "  \"firstName\": \"lastuser\",\r\n"
				+ "  \"lastName\": \"smith\",\r\n"
				+ "  \"email\": \"last.smith@gmail.com\",\r\n"
				+ "  \"password\": \"Test@1234\",\r\n"
				+ "  \"phone\": \"9876543431\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}")
		
		.log().all()
		
		.when()
		
		.post("user")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	
	String stringResponse= resp.asPrettyString();
	
	System.out.println(stringResponse);
	
//	JsonPath jp = resp.jsonPath();
//	
//	String messageValue = jp.getString("message");
//		
//		System.out.println("Message value is :"+messageValue);
		
		
	}
	
	@Test
	public void createUser1()
	{
		HashMap<String, Object> hm = new HashMap<String, Object>();
		
		hm.put("id", 0);
		hm.put("username", "hashmapuserevening");
		hm.put("firstName", "hashmap");
		hm.put("lastName", "mapinterface");
		hm.put("email", "hashmapuser@gmail.com");
		hm.put("password", "Test@1234");
		hm.put("phone", "9876543210");
		hm.put("userStatus", 0);
		
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.header("Content-Type", "application/json")
		
		.body(hm)
		
		.log().all()
		
		.when()
		
		.post("user")
		
		.then()
		
		.log().all()
		
		.extract()
		
		.response();
	
	JsonPath jp = resp.jsonPath();
	
	String messageValue = jp.getString("message");
		
		System.out.println("Message value is :"+messageValue);
		
		
	}



}
