package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.ResourceBundle;


// Created to perform -> Create, Read, Update & Delete request for the user API .
public class UserEndpointsUsingRoutesProperties {
	
	public static ResourceBundle getUrl() {
		// Method used for getting URL's from properties files
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(User userPayload) {
		
		// Get URL
		String postUrl = getUrl().getString("post_url");
		
		Response response = given()
								.accept(ContentType.JSON)
								.contentType(ContentType.JSON)
								.body(userPayload)
							.when()
								.post(postUrl);
			
		return response ;
	}
	
	public static Response getUser(String username) {
		String getUrl = getUrl().getString("get_url");
		Response response = given()
								.pathParam("username", username)
							.when()
								.get(getUrl);	
		return response;
	}
	
	
	public static Response updateUser(User userPayload, String username) {
		String updateUrl = getUrl().getString("update_url");
		Response response = given()
								.accept(ContentType.JSON)
								.contentType(ContentType.JSON)
								.pathParam("username", username)
								.body(userPayload)
							.when()
								.put(updateUrl);
		return response;										
	}
	
	
	public static Response deleteUser(String username) {
		String deleteUrl = getUrl().getString("delete_url");
		Response response = given()
								.pathParam("username", username)
							.when()
								.delete(deleteUrl);
		return response;
	}
	

}
