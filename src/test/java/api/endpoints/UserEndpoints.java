package api.endpoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.ResourceBundle;


// Created to perform -> Create, Read, Update & Delete request for the user API .
public class UserEndpoints {
	
	
	
	public static Response createUser(User userPayload) {
		Response response = given()
								.accept(ContentType.JSON)
								.contentType(ContentType.JSON)
								.body(userPayload)
							.when()
								.post(Routes.create_user_post_url);
			
		return response ;
	}
	
	public static Response getUser(String username) {
		Response response = given()
								.pathParam("username", username)
							.when()
								.get(Routes.get_user_get_url);	
		return response;
	}
	
	
	public static Response updateUser(User userPayload, String username) {
		Response response = given()
								.accept(ContentType.JSON)
								.contentType(ContentType.JSON)
								.pathParam("username", username)
								.body(userPayload)
							.when()
								.put(Routes.update_user_put_url);
		return response;										
	}
	
	
	public static Response deleteUser(String username) {
		Response response = given()
								.pathParam("username", username)
							.when()
								.delete(Routes.delete_user_delete_url);
		return response;
	}
	

}
