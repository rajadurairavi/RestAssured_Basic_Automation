package api;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Api_Automation {
	
	
	@Test
	public void getObject() {
		
		RestAssured
		.given()
		.when()
		.get("https://api.restful-api.dev/objects?id=3&id=5&id=10")
		.then()
		.statusCode(200).log().all();	
	}
	@Test
	public void createObject() {
		
		
		String body = """
				{
				"name" : "Raja mobile",
				"colour" : "black"
				}
				""";
		
		RestAssured
		.given()
		.header("Content-Type", "application/json")
		.body(body)
		.post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log()
		.all();
	}
	@Test
	public void getNewObject() {
		
		
		RestAssured
		.given()
		.when()
		.get("https://api.restful-api.dev/objects/ff8081819782e69e019adfec9ee15eb2")
		.then()
		.statusCode(200)
		.log()
		.all();
	}
	
	@Test
	public void createObjectExtractId() {
		
		String body = """
				{
				"name":"Raja Auto Mobile",
				"data":{
				"colour" : "black",
				"capacity": "256 GB"
				}
				}
				""";
		
	Response response = RestAssured
		.given()
		.header("Content-Type","application/json")
		.body(body)
		.when()
		.post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log()
		.all()
		.extract()
		.response();
		
	
	String id = response.jsonPath().getString("id");
	System.out.println("*************************************");
	System.out.println("Extracted id is "+ id);
		
		
	}
	@Test
	public void getObjectUsingExtractID() {
		
		
		String body = """
				{
				"name" : "Thangaraj Mobile",
				"data":{
				"colour" : "Red",
				"model" : "1994"
				}
				}
				""";
		
Response response = 	RestAssured
		.given()
		.header("Content-Type","application/json")
		.body(body)
		.when()
		.post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log()
		.all()
		.extract()
		.response();
	
String created_id = 	response.jsonPath().get("id");
System.out.println("Created id :"+ created_id);
	
Response res=	RestAssured
	.given()
	.when()
	.get("https://api.restful-api.dev/objects/"+created_id)
	.then()
	.statusCode(200)
	.log()
	.all()
	.extract()
	.response();	
		
	}
	@Test
	public void updateObjectUsingPut() {
		
		String body = """
				{
				"name":"divya mobile",
				"data":{
				"device":"Nokia",
				"model":"2000"
				}
				}
				""";
		
	Response response=	RestAssured
		.given()
		.header("Content-Type","application/json")
		.body(body)
		.when()
		.post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log()
		.all()
		.extract()
		.response();
	
	
	String id_Value = response.jsonPath().get("id");
	System.out.println("*******"+id_Value+"*****");
	
	String updatedbody = """
			{
			"name":"divya laptop",
			"data":{
			"device":"Samsung",
			"model":"2005"
			}
			}
			""";
	
	RestAssured
	.given()
	.header("Content-Type","application/json")
	.body(updatedbody)
	.when()
	.put("https://api.restful-api.dev/objects/"+id_Value)
	.then()
	.statusCode(200)
	.log()
	.all();
	System.out.println("*********Final validation**********");
	
	RestAssured
	.given()
	.when()
	.get("https://api.restful-api.dev/objects/"+id_Value)
	.then()
	.statusCode(200)
	.log()
	.all()
	.extract()
	.response();
	
	
	
	
		
	}
	
	@Test
	public void deleteObjectUsingId() {
		
		String body = """
				{
				"name":"pooja mobile",
				"data":{
				"device":"iphone",
				"model":"1800"
				}
				}
				""";
	System.out.println("************Step1*******");	
	Response response=	RestAssured
		.given()
		.header("Content-Type","application/json")
		.body(body)
		.when()
		.post("https://api.restful-api.dev/objects")
		.then()
		.statusCode(200)
		.log()
		.all()
		.extract()
		.response();
	
	
	String id_Value = response.jsonPath().get("id");
	System.out.println("*******"+id_Value+"*****");
	
	System.out.println("************Step2*******");	
	
	RestAssured
	.given()
	.when()
	.delete("https://api.restful-api.dev/objects/"+id_Value)
	.then()
	.statusCode(200)
	.log()
	.all();
	
	System.out.println("************Step3*******");
	
	RestAssured
	.given()
	.when()
	.get("https://api.restful-api.dev/objects/"+id_Value)
	.then()
	.statusCode(404)
	.log()
	.all();
	
		
	}
	
	

}
