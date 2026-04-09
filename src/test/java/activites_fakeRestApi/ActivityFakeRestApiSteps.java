package activites_fakeRestApi;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;


public class ActivityFakeRestApiSteps {
 Response response;
	public static int id;
	
	@Given("FakeRestAPI Base URI is set {string}")
	public void setUri(String Url)
	{
		RestAssured.baseURI=Url;
	}
	
	
	@When("the I send POST request to create pet at {string}")
	public void createActivity(String endpoint)
	{
	    response = given()
	            .contentType(ContentType.JSON)
	            .body("{\n" +
	                    "  \"id\": 1,\n" +
	                    "  \"title\": \"The Academy\",\n" +
	                    "  \"dueDate\": \"2026-03-24T07:35:45.451Z\",\n" +
	                    "  \"completed\": true\n" +
	                    "}")
	            .when()
	            .post(endpoint);

	    id =response.jsonPath().getInt("id");
	}
	
	@When("the I send GET request to get the pet at {string}")
	public void getActivity(String endpoint)
	{
		response=given().pathParam("id", id).when().get(endpoint);
	}
	
	@When("the I send PUT request to update pet at {string}")
	public void updateActivity(String endpoint)
	{
		response=given().pathParam("id",id).contentType(ContentType.JSON).body("{\r\n"
				+ "  \"id\": 0,\r\n"
				+ "  \"title\": \"The Oscar\",\r\n"
				+ "  \"dueDate\": \"2026-03-24T07:35:45.451Z\",\r\n"
				+ "  \"completed\": true\r\n"
				+ "}").when().put(endpoint);
		
	}
	
	@When("the I send DELETE request to delete the pet at {string}")
	public void deleteActivity(String endpoint)
	{
		response=given().pathParam("id", id).when().delete(endpoint);
	}
	
	@Then("the response status should be {int}")
	public void validateStatusCode(int code)
	{
		 response.then().statusCode(code);
	}
	 
}
