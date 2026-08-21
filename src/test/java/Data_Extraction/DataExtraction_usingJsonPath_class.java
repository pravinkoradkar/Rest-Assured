package Data_Extraction;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class DataExtraction_usingJsonPath_class {
	
	@Test
	public void getUsersDetail() {
		baseURI = "https://reqres.in";

		Response resp = given()

				.header("x-api-key", "reqres-free-v1")

				.when()

				.get("/api/users?page=2")

				.then()

				.extract()

				.response();

		String strResp = resp.asPrettyString();

		System.out.println(strResp);

		JsonPath jp = new JsonPath(strResp);

		String value = jp.getString("support.url");

		System.out.println(value);


}
	
	
	
	
}
