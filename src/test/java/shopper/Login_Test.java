package shopper;

import org.testng.annotations.Test;


import static io.restassured.RestAssured.*;

public class Login_Test {
	@Test
	public void loginTest() {
		given()
		.contentType("application/json")
		.relaxedHTTPSValidation()
		.body("{\r\n"
				+ "  \"email\": \"monomaypramanick@gmail.com\",\r\n"
				+ "  \"password\": \"Monomay@2004\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}")
		.when()
		.post("https://www.shoppersstack.com/shopping/users/login")
		.then()
		.assertThat().statusCode(200)
		.log().all();
		
	}
	
	@Test
	public void fetchData() {
		given()
		.contentType("application/json")
		.auth().oauth2("eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJtb25vbWF5cHJhbWFuaWNrQGdtYWlsLmNvbSBTSE9QUEVSIiwiZXhwIjoxNzczMTY3Njk2LCJpYXQiOjE3NzMxMzE2OTZ9.xI2pUqXbc1nrn_b-DVD5GE9I12edmfTwY0oA4VB6de8")
		.relaxedHTTPSValidation()
		.pathParam("shopperId", 363281)
		.when()
		.get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}")
		.then()
		.assertThat().statusCode(200)
		.log().all();
		
	}
}
