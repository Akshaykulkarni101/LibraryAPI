package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.specification.RequestSpecification;
import Utilities.Utils;
import Utilities.resources;
import Utilities.PayLoad;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.junit.Assert.*;
import static io.restassured.RestAssured.*;
public class steps {
	RequestSpecification ref;
	Response response;
	int postId ;
	
	@Given("CreatePostAPI payload with {string} {string} and {int}")
	public void create_post_api_payload_with_and(String title, String body, Integer userId) {
	    ref = given().spec(Utils.request()).body(PayLoad.createPostPayload(title,body, userId));
	}
	@When("user calls {string} using {string} http request")
	public void user_calls_using_http_request(String links, String method) {
		resources rr = resources.valueOf(links);
		//post
		if(method.equalsIgnoreCase("POST")) {
		response = ref.when().post(rr.gelinks())
		.then().log().ifValidationFails().spec(Utils.response()).contentType(ContentType.JSON).extract().response();
	
		}
		//get
		else if(method.equalsIgnoreCase("GET")) {
			response = ref.pathParam("id", postId)
					.when().get(rr.gelinks())
						.then().log().ifValidationFails().spec(Utils.response()).extract().response();
		}
		//update - patch
		else if(method.equalsIgnoreCase("PATCH")) {
			response = ref.pathParam("id", postId)  
					.body(PayLoad.UpdatePayload("How to message using Telegram"))
					.when().patch(rr.gelinks())
					.then().log().ifValidationFails().spec(Utils.response()).extract().response();
		}
		else if(method.equalsIgnoreCase("DELETE")) {
			response = ref.pathParam("id", postId)
					.when().delete(rr.gelinks())
					.then().log().ifValidationFails().spec(Utils.response()).extract().response();
		}
		}
	@Then("the API call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
		
		assertEquals(int1.intValue(),response.getStatusCode());
	}
	@Then("the {string} in the response body is present")
	public void the_in_the_response_body_is_present(String key) {
	   Object Value =  response.jsonPath().get(key);
	   assertNotNull(Value);
	   	    
	}
	@Given("store the {string} from the response")
	public void store_the_from_the_response(String key) {
		Integer id = response.jsonPath().getInt(key);
	    assertNotNull("ID is null in response", id);
	    postId= id;
	    System.out.println("Post Id is:" + postId);
	}


}
