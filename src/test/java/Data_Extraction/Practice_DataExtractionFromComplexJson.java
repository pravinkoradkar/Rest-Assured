package Data_Extraction;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Practice_DataExtractionFromComplexJson {
	
	@Test
	public void Ordercompelete() {
		baseURI="https://selsmart-stage-2.agger.in";
		
		String requestBody = "{"
		        + "\"applied_vouchers\":[],"
		        + "\"cartVal\":\"U2FsdGVkX1++aIWWYPOBLU4TH6T10erVMkD5QfEC/Pw=\","
		        + "\"coupon_data\":false,"
		        + "\"finalVal\":\"U2FsdGVkX19LAtsW4Fye4exyJG0ORQiz8y/4bOkhDpM=\","
		        + "\"ip_address\":\"14.99.33.42\","
		        + "\"session_code\":\"fe3gqhafx\","
		        + "\"address_id\":742,"
		        + "\"pickup_date\":\"2026-01-29\","
		        + "\"time_slot\":\"\","
		        + "\"user_id\":222,"
		        + "\"pickup_fees\":0,"
		        + "\"referBonus\":null,"
		        + "\"subtotal\":\"U2FsdGVkX19qLWD3igZRxEaT0GYgzKX757X7lv65nLk=\""
		        + "}";

		Response resp = given()
				
				       .header("x-csrf-token","q5ENjxfJ-Q_zyfiiZSUnd4_lb2j-BZ0oHKMQ")
				       .header("auth-token","eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJtb2JpbGVfbm8iOiI5Njg5NTU2NDMzIiwiaWF0IjoxNzY5NTg0MzczLCJleHAiOjE3Njk2MDU5NzN9.pzTU3F8xohBBDIVurqh45LaDtaWVMMljUiCRVQ_Ho4w")
				       .header("Cookie","_ga=GA1.1.1357834055.1764915492; _fbp=fb.1.1764915505931.218610557194910474; _csrf=lkUq6jeLKkd3PMd9KrJQdjLJ; _gcl_gs=2.1.k1$i1768457238$u210206615; __stdf=MA%3D%3D; __stgeo=IjAi; __stp=eyJ2aXNpdCI6InJldHVybmluZyIsInV1aWQiOiIzNmIyYzk1NC1lZDljLTRkYWQtYjI1NC01ODNlMDExNjRhZTIiLCJjayI6Ijk2ODk1NTY0MzMifQ%3D%3D; unbxd.netcoreId=IjNjODk0MzUxZDI3NDRiZmZjMjljNTg1ODViMTJiYWNhOWRhOGNhY2FhZGFjNzYzYTJjZjE1ZjJhM2RlNDI3NDQi; _clck=4lurll%5E2%5Eg2x%5E0%5E2165; __stbpnenable=MQ%3D%3D; __stattrb=eyJNT0JJTEUiOiI5Njg5NTU2NDMzIiwidXBkdCI6MTc2OTA2ODI1MDY5N30%3D; __sts=eyJzaWQiOjE3NjkwNjgyNDUwMzAsInR4IjoxNzY5MDY4MjgyMzMwLCJ1cmwiOiJodHRwcyUzQSUyRiUyRnNlbHNtYXJ0LXN0YWdlLTIuYWdnZXIuaW4lMkZvcmRlci1zdW1tYXJ5IiwicGV0IjoxNzY5MDY4MjgyMzMwLCJzZXQiOjE3NjkwNjgyNDUwMzAsInBVcmwiOiJodHRwcyUzQSUyRiUyRnNlbHNtYXJ0LXN0YWdlLTIuYWdnZXIuaW4lMkZjYXJ0JTJGbGlzdGluZyIsInBQZXQiOjE3NjkwNjgyODA3NzYsInBUeCI6MTc2OTA2ODI4MDc3Nn0%3D; _clsk=1k14ghd%5E1769068282940%5E5%5E1%5Ez.clarity.ms%2Fcollect; _ga_L7WM1JKDNY=GS2.1.s1769068235$o98$g1$t1769068283$j12$l0$h918225611; _gcl_au=1.1.970407843.1764915488.646450111.1769068245.1769068554; XSRF-TOKEN=UTKdrLwN--Zyq9hE0FpokTzkXVI6234VlP-Q; csrf_token=UTKdrLwN--Zyq9hE0FpokTzkXVI6234VlP-Q")
				       .header("content-type","application/json")
		               .body(requestBody)
		               .when()
		               .post("api/v1/order-complete/fe3gqhafx")
		               .then()
		               .extract()
		               .response();
		
		String ResponseAs = resp.asPrettyString();
		System.out.println("Output: "+ResponseAs);
		
		
		JsonPath js = resp.jsonPath();
		
		int Ordernumber = js.getInt("data.order_id");
		System.out.println("Ordernumber:"+Ordernumber);
		
		
	}

}
