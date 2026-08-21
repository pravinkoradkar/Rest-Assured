package Data_Extraction;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class DataExtractionFromReadyMadeJson {
	
		@Test
			public void fetchData()
			{
				String jsonData = "{\r\n"
						+ "    \"dashboard\": {\r\n"
						+ "        \"purchaseAmount\": 910,\r\n"
						+ "        \"website\": \"https://abc.com\"\r\n"
						+ "    },\r\n"
						+ "    \"course\": [\r\n"
						+ "        {\r\n"
						+ "            \"title\": \"selenium with python\",\r\n"
						+ "            \"cost\": 50,\r\n"
						+ "            \"copies\": 6\r\n"
						+ "        },\r\n"
						+ "        {\r\n"
						+ "            \"title\": \"playwright\",\r\n"
						+ "            \"cost\": 40,\r\n"
						+ "            \"copies\": 4\r\n"
						+ "        },\r\n"
						+ "        {\r\n"
						+ "            \"title\": \"RPA\",\r\n"
						+ "            \"cost\": 45,\r\n"
						+ "            \"copies\": 10\r\n"
						+ "        }\r\n"
						+ "    ]\r\n"
						+ "}";
				
				JsonPath jp = new JsonPath(jsonData);
				
				int valueOfPurchaseAmount = jp.getInt("dashboard.purchaseAmount");
				
				System.out.println(valueOfPurchaseAmount);
				
				int sizeOfCourse= jp.getInt("course.size()");
							
							System.out.println(sizeOfCourse);



}
		
		
}
