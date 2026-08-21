package basics;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class POST_CreateUser {
	
	String messageValue;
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
		
		.when()
		
		.post("user")
		
		.then()
		
		.extract()
		
		.response();
	
	String stringResponse= resp.asPrettyString();
	
	System.out.println(stringResponse);
	
	JsonPath jp = resp.jsonPath();
	
	 messageValue = jp.getString("message");
		
		System.out.println("Message value is :"+messageValue);
		
		
	}
	
//	@Test
	public void getData()
	{
		baseURI = "https://petstore.swagger.io/v2";
		
	Response resp = given()
		
		.when()
		
		.get("user/userevening")
		
		.then()
		
		.extract()
		
		.response();
	
	
	     String ss = resp.asPrettyString();
		
	      System.out.println(ss);
	
	       JsonPath jp = resp.jsonPath();
	
           String receivedUsername	= jp.getString("username");

           System.out.println(receivedUsername);

           Assert.assertEquals(receivedUsername, "userevening");
	 
           long idValue = jp.getLong("id");

           System.out.println("Id value is :"+idValue);


             String stringFormatIdValue = String.valueOf(idValue);


             Assert.assertEquals(stringFormatIdValue, messageValue);


}
	
	@Test
	public void Ordercompelete() {
		baseURI="https://front-uat.selsmart.in/";
		
		String requestBody = "\"applied_vouchers\":[],\"cartVal\":\"U2FsdGVkX18Nov0oBzzHm2axAipGtE2VMTrGUpBunhI=\",\"coupon_data\":false,\"finalVal\":\"U2FsdGVkX1/JHD/ynwMqdtDQ8PtnwfSIk+Qrb/BRP9o=\",\"ip_address\":\"14.99.33.42\",\"session_code\":\"86q0rp90c\",\"address_id\":1634,\"pickup_date\":\"2026-07-01\",\"time_slot\":\"\",\"user_id\":222,\"pickup_fees\":0,\"referBonus\":null,\"subtotal\":\"U2FsdGVkX1+pYPlgocGJUo/0u3UHimQCWcZQmAdMvgY=";

		Response resp = given()
				
				       .header("x-csrf-token","")
				       .header("auth-token","eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJtb2JpbGVfbm8iOiI5Njg5NTU2NDMzIiwiaWF0IjoxNzczNzMwNTAzLCJleHAiOjE3NzM3NTIxMDN9.PMhoNRHD9BVishsD-yAIp7kiFENu73LKbtgLv18HtVE")
				       .header("Cookie","_ga=GA1.1.1357834055.1764915492; _fbp=fb.1.1764915505931.218610557194910474; _csrf=NBFj2dbdQJGIX3ji3ZfMxYVP; __stdf=MA%3D%3D; __stp=eyJ2aXNpdCI6InJldHVybmluZyIsInV1aWQiOiJjNzM5NDE4OS0yOWRmLTRmZDktOTMwMC1jZjlmOTIwMTJlNzQiLCJjayI6Ijk2ODk1NTY0MzMifQ%3D%3D; unbxd.netcoreId=IjNjODk0MzUxZDI3NDRiZmZjMjljNTg1ODViMTJiYWNhOWRhOGNhY2FhZGFjNzYzYTJjZjE1ZjJhM2RlNDI3NDQi; _clck=4lurll%5E2%5Eg7b%5E0%5E2165; __stgeo=IjAi; __stbpnenable=MQ%3D%3D; __stattrb=eyJNT0JJTEUiOiI5Njg5NTU2NDMzIiwidXBkdCI6MTc4MjcxNDk2MDczM30%3D; __sts=eyJzaWQiOjE3ODI3MTMxODg1NzYsInR4IjoxNzgyNzIwMDM5ODA2LCJ1cmwiOiJodHRwcyUzQSUyRiUyRnNlbHNtYXJ0LXN0YWdlLmFnZ2VyLmluJTJGb3JkZXItc3VtbWFyeSIsInBldCI6MTc4MjcyMDAzOTgwNiwic2V0IjoxNzgyNzEzMTg4NTc2LCJwVXJsIjoiaHR0cHMlM0ElMkYlMkZzZWxzbWFydC1zdGFnZS5hZ2dlci5pbiUyRmNhcnQlMkZsaXN0aW5nIiwicFBldCI6MTc4MjcyMDAzODQ2OSwicFR4IjoxNzgyNzIwMDM4NDY5fQ%3D%3D; _clsk=89dmfm%5E1782720040446%5E62%5E1%5Ez.clarity.ms%2Fcollect; _gcl_au=1.1.927397121.1780548776.1929716912.1782719194.1782720040; _ga_L7WM1JKDNY=GS2.1.s1782713178$o259$g1$t1782720040$j39$l0$h2073473085; XSRF-TOKEN=JvpgXneA-e1fYTZtBYXBOCx4lYv4dErm1Bsc; csrf_token=JvpgXneA-e1fYTZtBYXBOCx4lYv4dErm1Bsc")
//				       .header("content-type","application/json")
		               .body(requestBody)
		               .when()
		               .post("api/v1/order-complete/fe3gqhafx")
		               .then()
		               .extract()
		               .response();
		
		String ResponseAs = resp.asPrettyString();
		System.out.println("Output: "+ResponseAs);
		
		
	}
	
	
	
}
