package shopper2;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;

import io.restassured.response.Response;
import pojo.ShopperLoginPojo;



public class ProductViewAction extends BaseClass {
	
	@Test
	public void loginTest() {

	   ShopperLoginPojo data=new ShopperLoginPojo("monomaypramanick@gmail.com", "Monomay@2004", "SHOPPER");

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
	
	
	
	
	@Test
	public void fetchData() {

	    Response res = given()
	            .contentType("application/json")
	            .auth().oauth2(jwt)
	            .relaxedHTTPSValidation()
//	            .pathParam("userId", userId)
	    .when()
	            .get("https://www.shoppersstack.com/shopping/products/alpha");

//	    productId=res.jsonPath().getInt("data[0].productId");
//	    res.prettyPrint();
	    List<Integer>productIds=res.jsonPath().getList("data.productId");
	    int productId=productIds.get(1);
	    System.out.println("product id is :"+ productId);
	    								
	}
}
