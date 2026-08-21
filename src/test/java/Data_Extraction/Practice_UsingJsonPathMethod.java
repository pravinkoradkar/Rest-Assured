package Data_Extraction;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Practice_UsingJsonPathMethod {
	
	@Test
	
	public void GetingDataFromServer() {
		
		 baseURI = "https://front-services.selsmart.in";
//		baseURI ="https://selsmart-stage-2.agger.in/";
		 
		
		 Response resp = given()
		
		      .when()
		
//		      .get("api/v1/fetch-user/2999999")
		      .get("api/v1/fetch-user/222")
		
		      .then()
		
		      .extract()
		
		      .response();
		 
		 System.out.println(resp.asPrettyString());
		 
		 JsonPath js = resp.jsonPath();
		 String valueOfName = js.getString("data.result.email");
		 System.out.println(valueOfName);
		
		
	}

}
