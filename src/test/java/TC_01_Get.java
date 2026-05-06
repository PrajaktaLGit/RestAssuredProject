import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class TC_01_Get {

	@Test
	void test_o1() {
		//Response response=RestAssured.get("https://jsonplaceholder.typicode.com/posts");
		Response response= get("https://jsonplaceholder.typicode.com/posts");
		System.out.println(response.getStatusCode());
		System.out.println(response.getBody());
		//System.out.println(response.asString());
		 System.out.println(response.getStatusLine());
		 
		 System.out.println(response.getContentType());
		 System.out.println(response.getHeader("content-type"));
		 
		 int statusCode = response.getStatusCode();
		 Assert.assertEquals(statusCode, 200);
	}
	@Test
	void test_02()
	{
		
		given().
			get("https://jsonplaceholder.typicode.com/posts")
		.then()
		    .statusCode(200)
		    .body("id[0]",equalTo(1));
		    
	}
}
