package apiTestingPractice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static org.hamcrest.Matchers.*;
@Test
public class testGetRequest {
	
	public void sendGetRequest()
	{
		Booking response= RestAssured
			.given()
				.baseUri("https://restful-booker.herokuapp.com")
				.contentType("application/json")
			.when()
				.get("/booking/2")
			.then()
				.statusCode(200)
				.body("firstname", equalTo("Susan"))
				.extract()
				.as(Booking.class);
		String firstname = response.getFirstName();
		System.out.println(response.getFirstName());
		System.out.println(response.getLastname());
		System.out.println(response.getbookingdates().checkin);
		System.out.println(response.getbookingdates().checkout);
		System.out.println(response.getAdditionalneeds());
		
		assert firstname.equals("Susan");
		
		
	}

}
