package Queryandpathparam;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Pathparam {
	
//	Example 1:
	@Test
	public void fetchUserInformation() {
	 baseURI = "https://reqres.in";

		Response resp = given()

						.header("x-api-key", "reqres-free-v1")
						
						.pathParam("pathParam", "2")
						
						.log().all()

						.when()

						.get("api/users/{pathParam}")
						
						.then()
						
						.log().all()
						
						.extract()
						
						.response();
		
		String strResp = resp.asPrettyString();

		System.out.println(strResp);

	}
	
//	Example 2:
		@Test
			public void fetchUserInformation1() {
				baseURI = "https://reqres.in";

				Response resp = given()

								.header("x-api-key", "reqres-free-v1")
								
								.pathParam("pathParam1", "2")
								
								.pathParam("pathParam2", "3")
								
								.log().all()

								.when()

								.get("api/users/{pathParam1}/{pathParam2}")
								
								.then()
								
								.log().all()
								
								.extract()
								
								.response();
				
				String strResp = resp.asPrettyString();

				System.out.println(strResp);

			}
		
//		Example 3:
			@Test
			public void fetchUserInformation2() {
				baseURI = "https://reqres.in";

				Response resp = given()

								.header("x-api-key", "reqres-free-v1")
								
//								.pathParam("pathParam1", "2")
								
								.pathParams("pathParam1", "2", "pathParam2", "3")
								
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
