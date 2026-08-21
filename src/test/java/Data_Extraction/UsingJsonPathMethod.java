package Data_Extraction;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class UsingJsonPathMethod {
	
	@Test
	public void getDataFromServer()
	{
		baseURI = "https://petstore.swagger.io/v2/";
		
     Response resp = given()
		
		.when()
		
		.get("user/pravinapi")
		
		.then()
		
		.extract()
		
		.response();

        JsonPath jp = resp.jsonPath();

	    String valueOfFirstName = jp.getString("firstName");
	
	    System.out.println(valueOfFirstName);
	    
	
        int userStatusValue = jp.getInt("userStatus");
	
	     System.out.println(userStatusValue);
	
	      long valueOfId = jp.getLong("id");
	        System.out.println(valueOfId);

	
	}

}
