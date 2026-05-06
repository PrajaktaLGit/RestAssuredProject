package apiTestingPractice;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import apiTestingPractice.BookingDates;
import apiTestingPractice.Booking;

public class testPostRequest {
	
	@Test
	public void sendPostRequest(){
			
		Booking newBookingJson = new Booking();
		BookingDates newbookingdates = new BookingDates();

		newBookingJson.setFirstname("PJ");
		newBookingJson.setLastname("LL");
		newBookingJson.setTotalprice(1000);  
		newBookingJson.setDepositpaid(true);
		newBookingJson.setAdditionalneeds("Breakfast");

		newbookingdates.setCheckin("2018-01-01");
		newbookingdates.setCheckout("2018-01-03");

		newBookingJson.setBookingdates(newbookingdates);

		RestAssured
		    .given()
		        .baseUri("https://restful-booker.herokuapp.com")
		        .header("Content-Type", "application/json")
		        .log().all()
		        .body(newBookingJson)
		    .when()
		        .post("/booking")
		    .then()
		        .log().all()
		        .statusCode(200);
	}
}
