package API.endPoints;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import API.payload.User;


//Created for performing Create, Read, updates , Delete requests of the User API

public class UserEndPoints2 {
	
	//load properties files
	  public static ResourceBundle getURL()
		{
			ResourceBundle routes= ResourceBundle.getBundle("routes");//load properties file
			return routes;
		}
	
	
		public static Response createUser(User payload) {
			
			
			//get the post URL
			String post_url=getURL().getString("post_url");
			
		Response response=	given()
			 .contentType(ContentType.JSON)
			 .accept(ContentType.JSON)
			 .body(payload)
			.when()
			//  .post(Routes.POST_URL);
			 .post(post_url);
		return response;
		}
		
		public static Response readUser(String username)
		{
			//get url
			String get_url=getURL().getString("get_url");
			Response response = given()
					.pathParam("username",username)
					.when()
						//.get(Routes.GET_URL);\
						.get(get_url);
			
			return response;
						
		}
		
		public static Response updateUser(String username,User payload) {
			
			
			//update url
			String updateURL=getURL().getString("update_url");
			Response response=	given()
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .pathParam("username", username)
				 .body(payload)
				.when()
				//  .put(Routes.UPDATE_URL);
				 .put(routes.UPDATE_URL);
			
			return response;
			}
		
		
		public static Response deleteUser(String username)
		{	//delete url
			String deleteUrl=getURL().getString("delete_url");
			
			Response response = given()
					.pathParam("username",username)
					.when()
						//.delete(Routes.DELETE_URL);
					.delete(deleteUrl);
			
			return response;
						
		}
		
		
}
