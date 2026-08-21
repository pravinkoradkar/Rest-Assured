package basics;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GET_SingleUserDetails2 {
	
	@Test
	public void fetchUserInformation() {
		
//		RestAssured.baseURI = "https://selsmart-stage-2.agger.in";
//
//		Response resp = RestAssured.given()
//
//						.header("x-api-key", "reqres-free-v1")
//
//						.when()
//
//						.get("api/v1/fetch-user/222");
//
//		String strResp = resp.asPrettyString();
//
//		System.out.println(strResp);
		
		
		
		       baseURI = "https://front-services.selsmart.in";

		Response resp = given()

//						.header("x-api-key", "reqres-free-v1")

						.when()

						.get("api/v1/fetch-user/299999");

		String strResp = resp.asPrettyString();

		System.out.println(strResp);


	}



}
