package TestingMG_22th.Demo;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class PostRequest {



	// TODO Auto-generated method stub
	public static void main(String[] args) {
		RestAssured.baseURI = "https://api.github.com/";

		String token = "Enter your token here";
		String body = "{\"name\": \"RestAssured_demo\",\"description\": \"Created using GitHub REST API\", \"private\": false\"}";

		Response response = (Response) given().relaxedHTTPSValidation().header("Authorization", "Bearer " + token)
				.when().header("Accept", "application/vnd.gitHub+json").body(body).post("/user/repos");

		int statusCode = response.statusCode();

		System.out.println(statusCode);

	}

}
