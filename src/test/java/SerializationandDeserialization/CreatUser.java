package SerializationandDeserialization;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import Pojo.CreateUserRequestBody;
import Pojo.CreateUserResponseBody;


public class CreatUser {
	
	@Test
	
public void creationOfUser() {
	
	CreateUserRequestBody obj= new CreateUserRequestBody();
	
	obj.setId(0);
	obj.setUsername("TestingUser");
	obj.setFirstName("Pravin");
	obj.setLastName("Koradkar");
	obj.setEmail("pravinkoradkae45@gmai.com");
	obj.setPassword("Pravin@789");
	obj.setPhone("9689553466");
	obj.setUserStatus(0);

	baseURI = "https://petstore.swagger.io/v2";

	CreateUserResponseBody responseObject = given()

		.header("Content-Type", "application/json")

		.body(obj)

		.log().all()

		.when()

		.post("user")

		.then()

		.log().all()

		.extract()

		.response().as(CreateUserResponseBody.class);


	
	String messageValue = responseObject.getMessage();
	
	
	System.out.println(messageValue);


		
		

}
}
