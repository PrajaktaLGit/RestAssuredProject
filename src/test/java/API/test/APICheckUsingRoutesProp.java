package API.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import API.endPoints.UserEndPoints2;
import API.payload.User;
import io.restassured.response.Response;
public class APICheckUsingRoutesProp {
	
	Faker faker;
	User userpayload;
	String usernameForDelete;
	@BeforeClass
	public void setUpData()
	{
		faker = new Faker();
		userpayload= new User();
		
		userpayload.setId(faker.idNumber().hashCode());
	//	usernameForDelete=;
		//System.out.println("user name is "+usernameForDelete);
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastname(faker.name().lastName());
		userpayload.setEmail(faker.internet().emailAddress());
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		userpayload.setPassword(faker.internet().password(5, 10));
	}
	
	@Test(priority=1)
	public void TestPostUser()
	{
	Response response=	UserEndPoints2.createUser(userpayload);
	
	response.then().log().all();
	
	
	Assert.assertEquals(response.getStatusCode(),200);
	
	}
	
	@Test(priority=2)
	public void TestGetUserByName()
	{
		Response response = UserEndPoints2.readUser(this.userpayload.getUsername());
		 response.then().log().all();
		 ;
		 Assert.assertEquals(response.getStatusCode(),200);
		 
	}
	@Test
	public void TestUpdateUser()
	{
		
		//update data using payload
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastname(faker.name().lastName());
		
	Response response=	UserEndPoints2.updateUser(this.userpayload.getUsername(),userpayload);;
	
	response.then().log().all();
	response.then().log().body().statusCode(200);
	
	Assert.assertEquals(response.getStatusCode(),200);
	
	//checking data after update
		Response responseAfterupdate=UserEndPoints2.readUser(this.userpayload.getUsername());
		Assert.assertEquals(responseAfterupdate.getStatusCode(),200);
	}

	
	@Test
	public void deleteByUserName()
	{
		Response response =	UserEndPoints2.deleteUser(this.userpayload.getUsername());
		//Response response =UserEndPoints2.deleteUser(usernameForDelete);
		Assert.assertEquals(response.getStatusCode(),200);
	}
}


