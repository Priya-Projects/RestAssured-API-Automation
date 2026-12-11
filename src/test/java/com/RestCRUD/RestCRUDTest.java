package com.RestCRUD;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class RestCRUDTest {
	/*CRUD Operations
	 * C-Create(POST)
	 * R-Read(GET)
	 * U-Update-PUT and PATCH
	 * D-Delete
	 */
	   @BeforeClass
	    public static void setup() {
	        RestAssured.baseURI = "https://reqres.in/api";
	        Response response;
	   }
	   
	   @Test
	   public static void getUsersList()
	   {
		   Response response=given()
		   .when()
		   .get("/users?page=2")
		   .then()
		   .assertThat()
		   .statusCode(200)
		   .extract()
		   .response();
		   
		   int pageNumber=response.path("page");
				   Assert.assertEquals(pageNumber,2);
				   
			List<Object> dataList;
			
				dataList = response.path("data");
				Assert.assertFalse(dataList.isEmpty());
							}
			
			@Test
			public static void getSingleUserdetails()
			{
				 Response response=given()
					.when()
		            .get("/users/2")
		            .then()
		            .statusCode(200)
		            .extract()
		            .response();
		            
				 int id=response.path("data.id");
				 String email=response.path("data.email");
		            Assert.assertEquals(id, 2);
		            Assert.assertEquals(email, "janet.weaver@reqres.in");
		            //.body("data.email", equalTo("janet.weaver@reqres.in"));
			}
			
			@Test
			/*public static void postCreatingNewUser()
			{
				JSONObject requestBody=new JSONObject();
				//JSONPath jsonpath=Response response.jsonpath();
				requestBody.put("name", "Mike Doe");
				requestBody.put("job", "API tester");
				
				Response response=given()
						 .contentType(ContentType.JSON)
						 .body(requestBody.toString())
						.when()
						.post("/users")
						.then().log()
						.all()
						.statusCode(201)
						.extract()
						.response();
				String id=response.path("id");
				String name=Response response.jsonpath().asString("data.name");
				String job=response.path("data.job");
				Assert.assertFalse(id.isEmpty());
				Assert.assertEquals(name, "Mike Doe");
	            Assert.assertEquals(job, "API tester");
	            
				
			}*/
			public void postCreatingNewUser() {
		        //JSONObject requestBody = new JSONObject();
				Map<String, String> requestBody=new HashMap<>();
		        requestBody.put("name", "Mike Doe");
		        requestBody.put("job", "API tester");

		        Response response = given()
		                                .contentType(ContentType.JSON)
		                                //.body(requestBody.toString()) // With JSONObject, toString() produces real JSON, so toString() has to be used only when we use JSONObject requestBody = new JSONObject(); 
		                                .body(requestBody) // Rest Assured converts the Map to JSON
		                                .log().all()
		                            .when()
		                                .post("/users")
		                            .then()
		                            	.statusCode(201)
		                            	.log().all()
		                            	.extract()
		                            	.response();
		                                
		        String name = response.jsonPath().getString("name");
		        String job = response.jsonPath().getString("job");
		        int statusCode = response.getStatusCode(); // Get status code
		        
		        //Assertions
		        Assert.assertEquals(statusCode, 201, "Expected status 201 when creating a user");
		        Assert.assertEquals(name, "Mike Doe");
		        Assert.assertEquals(job, "API tester");
		        Assert.assertNotNull(response.jsonPath().getString("id"));
		        Assert.assertNotNull(response.jsonPath().getString("createdAt"));
		        String responseBody=response.asString();
		        System.out.println(responseBody);
		    }
			
			@Test
			public void patchToUpdateUserJob()
			{
				Map<String, String> requestBody=new HashMap<>();
		        
		        requestBody.put("job", "Senior Test Manager");

		        Response patchResponse = given()
		                                .contentType(ContentType.JSON)
		                                .body(requestBody) // Rest Assured converts the Map to JSON
		                                .log().all()
		                            .when()
		                                .patch("/users/2")
		                            .then()
		                            	.statusCode(200)
		                            	.log().all()
		                            	.extract()
		                            	.response();
		                                
		              		        
		        String updatedJob = patchResponse.jsonPath().getString("job");
		        int patchStatusCode = patchResponse.getStatusCode(); // Get status code
		        
		      //Assertions
		        Assert.assertEquals(patchStatusCode, 200, "Expected status 200 when updating a user");
		        Assert.assertEquals(updatedJob, "Senior Test Manager");
		        Assert.assertNotNull(patchResponse.jsonPath().getString("updatedAt"));
		        String putResponseBody=patchResponse.asString();
		        System.out.println(putResponseBody);    	
            
			}
			
			@Test
			public void postCreateThenPutUpdateUser() // Add a comment that reqres doesn't persist data, so this test checks the chaining mechanics (reading a value from one response and using it in the next request), not a real update.
			{
				Map<String, String> requestBody=new HashMap<>();
		        requestBody.put("name", "Mike Doe");
		        requestBody.put("job", "API tester");

		        Response postResponse = given()
		                                .contentType(ContentType.JSON)
		                                //.body(requestBody.toString()) // With JSONObject, toString() produces real JSON, so toString() has to be used only when we use JSONObject requestBody = new JSONObject(); 
		                                .body(requestBody) // Rest Assured converts the Map to JSON
		                                .log().all()
		                            .when()
		                                .post("/users")
		                            .then()
		                            	.statusCode(201)
		                            	.log().all()
		                            	.extract()
		                            	.response();
		                                
		        String name = postResponse.jsonPath().getString("name");
		        String job = postResponse.jsonPath().getString("job");
		        int statusCode = postResponse.getStatusCode(); // Get status code
		        
		      //Assertions
		        Assert.assertEquals(statusCode, 201, "Expected status 201 when creating a user");
		        Assert.assertEquals(name, "Mike Doe");
		        Assert.assertEquals(job, "API tester");
		        Assert.assertNotNull(postResponse.jsonPath().getString("id"));
		        String postRequestID = postResponse.jsonPath().getString("id");
		        Assert.assertNotNull(postResponse.jsonPath().getString("createdAt"));
		        String postResponseBody=postResponse.asString();
		        System.out.println(postResponseBody);
		        
		        requestBody.put("name", "Priya");
		        requestBody.put("job", "Test Automation Engineer");
		        Response putResponse = given()
                        .contentType(ContentType.JSON)
                        //.body(requestBody.toString()) // With JSONObject, toString() produces real JSON, so toString() has to be used only when we use JSONObject requestBody = new JSONObject(); 
                        .body(requestBody) // Rest Assured converts the Map to JSON
                        .log().all()
                    .when()
                        .put("/users/" +postRequestID)
                    .then()
                    	.statusCode(200)
                    	.log().all()
                    	.extract()
                    	.response();
		        
		        String updatedName = putResponse.jsonPath().getString("name");
		        String updatedJob = putResponse.jsonPath().getString("job");
		        int putStatusCode = putResponse.getStatusCode(); // Get status code
		        
		      //Assertions
		        Assert.assertEquals(putStatusCode, 200, "Expected status 200 when updating a user");
		        Assert.assertEquals(updatedName, "Priya");
		        Assert.assertEquals(updatedJob, "Test Automation Engineer");
		        //Assert.assertNotNull(putResponse.jsonPath().getString("id")); // This is line will throw an assertion exception because Reqres does not store the resource that was created during post request.
		        //The demo may still return a 200 with the data you sent, because it just echoes it back. What doesn't happen is a real update of the stored resource, since nothing was stored. So a test like this on reqres can pass without proving the update worked. That's why you can only check the response, not the real state.
		        Assert.assertNotNull(putResponse.jsonPath().getString("updatedAt"));
		        String putResponseBody=putResponse.asString();
		        System.out.println(putResponseBody);    	
           
			}
			
			@Test
			public void deleteUser()
			{
				Response deleteResponse = given()
										 .when()
										 	.delete("users/2")
										 .then()
										 	.statusCode(204)
										 	.log().all()
										 	.extract()
										 	.response();
				int deleteStatusCode = deleteResponse.getStatusCode();
				//Assertions
		        Assert.assertEquals(deleteStatusCode, 204, "Expected status 204 when deleting a user");
		        Assert.assertTrue(deleteResponse.asString().isEmpty(), "Expected an empty body for 204");
				
			}
		}
	   
	   

