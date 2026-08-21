package Data_Extraction;

import org.testng.annotations.Test;


import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class DataExtractionFromComplexJson {
	

	@Test
	public void getUsersDetail()
	{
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
		
		JsonPath jp = resp.jsonPath();
		
		int valueOfPerPage = jp.getInt("per_page");
		
		System.out.println(valueOfPerPage);//6
		
		String urlValue = jp.getString("support.url");
		
		System.out.println(urlValue);//https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral
		
		
		String firstNameValue = jp.getString("data[0].first_name");
		
		System.out.println(firstNameValue);//Michael
		
		
		String emailOfSecondIndex = jp.getString("data[2].email");
		
		System.out.println(emailOfSecondIndex);
		
		
//	    int lengthOfData = jp.getInt("data.size()");
//		
//		System.out.println("Length of data is "+lengthOfData);
//		
//		int lengthOfFeaturesArray = jp.getInt("_meta.features.size()");
//		
//		for(int i=0; i<lengthOfFeaturesArray; i++ )
//		{
//			System.out.println(jp.getString("_meta.features["+i+"]"));
//		}
		
		
		Object textvalue = jp.get("support.text");
		System.out.println(textvalue);

		
		
		
	}
	



}
