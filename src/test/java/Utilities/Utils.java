package Utilities;


import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Utils {
	
public static RequestSpecification request() {
		
		RequestSpecification req= new RequestSpecBuilder()
				.setBaseUri("https://jsonplaceholder.typicode.com")
				.setContentType("application/json")
				.build();
		return req;
	}
	
	
	public static ResponseSpecification response() {
		ResponseSpecification res = new ResponseSpecBuilder().build();
		return res;
	}

}
