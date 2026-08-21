package Queryandpathparam;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Queryparam {
	
//	Example 1:
	
//	@Test
	public void getUsersList() {
	            baseURI = "https://reqres.in";

				given()

				.header("x-api-key", "reqres-free-v1")
				
				.queryParam("page", "2")

				.log().all()

				.when()

				.get("/api/users")

				.then()

				.log().all()

				.extract()
				
				.response();

	}
	
//	Example 2:
	
		@Test
		public void getUsersList1() {
			baseURI = "https://reqres.in";

					given()

					.header("x-api-key", "reqres-free-v1")
					
//					.queryParam("page", "2")
//					
//					.queryParam("line", "4")
					
					.queryParams("page", "2", "line", "4", "word", "6")

					.log().all()

					.when()

					.get("/api/users")

					.then()

					.log().all()

					.extract()
					
					.response();

		}



}
