package API.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import API.endPoints.UserEndPoints;
import API.payload.User;
import io.restassured.response.Response;
public class userTest {
	
	Faker faker;
	User userpayload;
	@BeforeClass
	public void setUpData()
	{
		faker = new Faker();
		userpayload= new User();
		
		userpayload.setId(faker.idNumber().hashCode());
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
	Response response=	UserEndPoints.createUser(userpayload);
	
	response.then().log().all();
	
	
	Assert.assertEquals(response.getStatusCode(),200);
	
	}
	
	@Test(priority=2)
	public void TestGetUserByName()
	{
		Response response = UserEndPoints.readUser(this.userpayload.getUsername());
		 response.then().log().all();
		 ;
		 Assert.assertEquals(response.getStatusCode(),200);
		 
	}
	
	public void TestUpdateUser()
	{
		
		//update data using payload
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastname(faker.name().lastName());
		
	Response response=	UserEndPoints.updateUser(this.userpayload.getUsername(),userpayload);;
	
	response.then().log().all();
	response.then().log().body().statusCode(200);
	
	Assert.assertEquals(response.getStatusCode(),200);
	
	//checking data after update
		Response responseAfterupdate=UserEndPoints.readUser(this.userpayload.getUsername());
	
	}

	
	@Test
	public void deleteByUserName()
	{
		Response response =	UserEndPoints.deleteUser(this.userpayload.getUsername());
		Assert.assertEquals(response.getStatusCode(),200);
	}
}


