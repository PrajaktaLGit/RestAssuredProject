package apiTestingPractice;
import org.testng.annotations.Test;

import  io.restassured.RestAssured;
//import io.restassured.response.ValidatableResponse;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import static org.hamcrest.Matchers.*;

import java.util.*;
public class curlToAutomation {

	@Test
	public void curlToPutRequest() {
		//curl -X PUT 'https://fakestoreapi.com/products/1'
		// -H 'Content-Type: application/json' 
		//-d '{"title": "Updated Product", "price": 39.99}'
		Map<String,Object> body= new HashMap<>();
		body.put("title","Updated Product");
		body.put("price",39.99);
		Response response =(Response) RestAssured.
			given()	
				.baseUri("https://fakestoreapi.com")
				.contentType("application/json")
				.body(body)
			.when()
				.put("/products/1")
			.then()
				.statusCode(200);
				
		System.out.println("status code is 200 "+response.asString());
		
	}
	
	@Test
	public void getRequest()
	{
		ValidatableResponse response =  RestAssured
			.given()
				.baseUri("https://fakestoreapi.com")
			.when()
				.get("/products/1")
			.then()
				.log()
				.all();
				
			//.then()
			//	.body("price", equalTo("39.99"));
				
		//System.out.println(response.get

	}
}
