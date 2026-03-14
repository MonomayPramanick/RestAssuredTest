package shopper;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Response_LoginTest {
	String userId;
	String jwt;
	@Test()
	public void loginTest() {

	    HashMap<String, String> m = new HashMap<String, String>();

	    m.put("email", "monomaypramanick@gmail.com");
	    m.put("password", "Monomay@2004");
	    m.put("role", "SHOPPER");

	    Response r=given()
	        .contentType("application/json")
	        .relaxedHTTPSValidation()
	        .baseUri("https://www.shoppersstack.com/shopping")
	        .body(m).when()
	        .post("/users/login");
	   

	    r.then()
	        .assertThat().statusCode(200)
	        .log().all();
	    
	    userId=r.jsonPath().getString("data.userId");
	    System.out.println("userId:"+userId);
	    jwt=r.jsonPath().getString("data.jwtToken");
	    System.out.println("JWT:"+jwt);
	}
	@Test(dependsOnMethods = "loginTest")
	public void fetchData() {
		given()
		.contentType("application/json")
		.auth().oauth2(jwt)
		.relaxedHTTPSValidation()
		.pathParam("userId", userId)
		.when()
		.get("https://www.shoppersstack.com/shopping/shoppers/{userId}")
		.then()
		.assertThat().statusCode(200)
		.log().all();
		
	}
}
