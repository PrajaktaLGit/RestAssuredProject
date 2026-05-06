package API.endPoints;
import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import API.payload.User;


//Created for performing Create, Read, updates , Delete requests of the User API

public class UserEndPoints {
	
	
		public static Response createUser(User payload) {
			
		Response response=	given()
			 .contentType(ContentType.JSON)
			 .accept(ContentType.JSON)
			 .body(payload)
			.when()
			  .post(routes.POST_URL);
		
		return response;
		}
		
		public static Response readUser(String username)
		{
			
			Response response = given()
					.pathParam("username",username)
					.when()
						.get(routes.GET_URL);
			
			return response;
						
		}
		
		public static Response updateUser(String username,User payload) {
			
			Response response=	given()
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .pathParam("username", username)
				 .body(payload)
				.when()
				  .put(routes.UPDATE_URL);
			
			return response;
			}
		
		
		public static Response deleteUser(String username)
		{
			
			Response response = given()
					.pathParam("username",username)
					.when()
						.delete(routes.DELETE_URL);
			
			return response;
						
		}
		
		
}
