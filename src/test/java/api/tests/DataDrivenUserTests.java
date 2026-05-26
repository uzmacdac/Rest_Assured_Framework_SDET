package api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenUserTests {

	@Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
	public void createUserUsingPOST(String userID, String Username, String fname, String lname, String email, String pwd, String phone) {
		User userPayload = new User();
		//userPayload.setId(Integer.parseInt(userID));
		if (userID != null && !userID.trim().isEmpty()) {
			userPayload.setId(Integer.parseInt(userID));
		} else {
		    throw new RuntimeException(
		        "UserID is empty in Excel"
		    );
		}
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setUsername(Username);
		userPayload.setEmail(email);
		userPayload.setPassword(pwd);
		userPayload.setPhone(phone);
		
		Response response = UserEndpoints.createUser(userPayload);
				
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
	public void deleteUserUsingDELETE(String Username) {
		Response response = UserEndpoints.deleteUser(Username);
		// response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	
	
	
}
