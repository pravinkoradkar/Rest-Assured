package Data_Extraction;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.concurrent.TimeUnit;
import static io.restassured.RestAssured.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.Headers;
import io.restassured.response.Response;

public class ExtractionOfPropertiesFromResponse {
	

	@Test
	public void createUser1()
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
		
	     .post("user")
	
	     .then()
	
	     .extract()
	
	     .response();

            String stringResponse= resp.asPrettyString();

              System.out.println(stringResponse);
              
              
              int stsCode	= resp.statusCode();// to fetch the status code
          	
          	System.out.println(stsCode);
          	
          	
          	String stsLine = resp.statusLine();// status line e.g. HTTP/1.1 200 OK
          	
          	Assert.assertEquals(stsCode, 200);
          		
          	System.out.println(stsLine);
          	
          	
          	long responseTime = resp.getTime();// to get the response time
          	
          	System.out.println(responseTime);
          	
        	
        	long responseTimeInSeconds = resp.getTimeIn(TimeUnit.SECONDS);
        	
        	System.out.println(responseTimeInSeconds);
        	

        	Headers allHeaders = resp.headers();// fetch all the headers
        	
        	System.out.println(allHeaders);
        	
        	String valueOfHeader = resp.getHeader("Content-Type");
        	
        	System.out.println(valueOfHeader);
        	




	}
}
