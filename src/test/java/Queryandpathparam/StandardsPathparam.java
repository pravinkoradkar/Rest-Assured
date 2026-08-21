package Queryandpathparam;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.response.Response;
public class StandardsPathparam {
	
	@Test
	public void fetchUserInformation() {
		baseURI = "https://reqres.in";

		
		HashMap<String, String> hm = new HashMap<String, String>();
		hm.put("pathParam1", "2");
		hm.put("pathParam2", "3");
		
		Response resp = given()

						.header("x-api-key", "reqres-free-v1")
						
//						.pathParam("pathParam1", "2")
						
//						.pathParams("pathParam1", "2", "pathParam2", "3")
						
						.pathParams(hm)
						
						.log().all()

						.when()

						.get("api/users/{pathParam2}/{pathParam1}")
						
						.then()
						
						.log().all()
						
						.extract()
						
						.response();
		
		String strResp = resp.asPrettyString();

		System.out.println(strResp);
//		https://admin-selsmart-stage.agger.in/customer?page=1&limit=100

	}
	
	public void FetchCutomerInformation() {
		baseURI = "https://admin-selsmart-stage.agger.in";

		
		HashMap<String, String> hm = new HashMap<String, String>();
		hm.put("pathParam1", "2");
		hm.put("pathParam2", "3");
		
		Response resp = given()

						.header("x-api-key", "reqres-free-v1")
						
//						.pathParam("pathParam1", "2")
						
//						.pathParams("pathParam1", "2", "pathParam2", "3")
						
						.pathParams(hm)
						
						.log().all()

						.when()

						.get("api/users/{pathParam2}/{pathParam1}")
						
						.then()
						
						.log().all()
						
						.extract()
						
						.response();
		
		String strResp = resp.asPrettyString();

		System.out.println(strResp);
	
	
	}


}
