package shopper2;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import pojo.ShopperLoginPojo;

import static io.restassured.RestAssured.*;

public class ShopperLoginTest extends BaseClass {
	@Test
	public void loginTest() {
		ShopperLoginPojo data= new ShopperLoginPojo("monomaypramanick@gmail.com","Monomay@2004", "SHOPPER");
		    Response r=given()
		        .contentType("application/json")
		        .relaxedHTTPSValidation()
		        .baseUri("https://www.shoppersstack.com/shopping")
		        .body(data).when()
		        .post("/users/login");
		   
	
		    r.then()
		        .assertThat().statusCode(200)
		        .log().all();
		    
		    userId=r.jsonPath().getString("data.userId");
		    System.out.println("userId:"+userId);
		    jwt=r.jsonPath().getString("data.jwtToken");
		    System.out.println("JWT:"+jwt);
		}
	
}

