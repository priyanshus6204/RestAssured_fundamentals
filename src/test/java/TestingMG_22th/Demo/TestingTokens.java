package TestingMG_22th.Demo;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TestingTokens {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String exp_StatusValue ="201 Created";
		RestAssured.baseURI = "https://reqres.in";
		String token = "Enter your token here";
		String ep2 = "/users/priyanshus6204/repos";
		
	
		
		String res = RestAssured
				.given().relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + token).get(ep2).statusLine();
		
		
		String res1= RestAssured
				.given().relaxedHTTPSValidation()
				.header("Authorization", "Bearer " + token).get(ep2).statusLine();
		
		String StatusBody1 = RestAssured
					.given().relaxedHTTPSValidation()
					.header("Authorization", "Bearer " + token) 
					.get(ep2).getBody().asPrettyString();
					
		
	
		System.out.println("The response is : "+ res);
		System.out.println("The response is : "+ res1);
		System.out.println("The response is : "+ StatusBody1);

		
		
		
		
		
		
		
		
		
//		String EndP = "/api/users";
//		String apiKey = "reqres-free-v1";
//
//
//
//		Response response = RestAssured.given().relaxedHTTPSValidation().auth().oauth2(apiKey).when().get(EndP).then()
//				.extract().response();
//
//		int scode = response.getStatusCode();
//		System.out.println("The Status Code is : " + scode);
//
//		// extracting status line
//		String statusLine = response.statusLine();
//		int statusCode1 = response.getStatusCode();
//		String statusLine1 = response.getStatusLine();
//
//		String bodyData = response.getBody().asPrettyString();
//		System.out.println(bodyData);
////		Assert.assertEquals(statusLine, "The Status Code is : "); 

	}

}
