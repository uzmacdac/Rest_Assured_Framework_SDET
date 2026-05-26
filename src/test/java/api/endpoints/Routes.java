package api.endpoints;




// endpoint = https://petstore.swagger.io/
// Create User (POST) = https://petstore.swagger.io/v2/user
// Get User (GET) using Username = https://petstore.swagger.io/v2/user/{username}
// Update User (PUT) using Username = https://petstore.swagger.io/v2/user/{username}
// Delete User (DELETE) using Username = https://petstore.swagger.io/v2/user/{username}

public class Routes {
	public static String base_url = "https://petstore.swagger.io/";
	
	// User Module
	public static String create_user_post_url = base_url+"v2/user";
	public static String get_user_get_url =  base_url+"v2/user/{username}";
	public static String update_user_put_url = base_url+"v2/user/{username}";
	public static String delete_user_delete_url = base_url+"v2/user/{username}";


}
