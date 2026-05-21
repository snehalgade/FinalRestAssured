package com.steps;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.hamcrest.Matchers;

import com.Auth.AuthType;
import com.service.EmployeeService;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class EmployeeSteps {
	Response response;

	@When("User create new employee without Authentication")
	public void user_create_new_employee_without_authentication() {
		response = EmployeeService.postEmployeeservice(AuthType.NO_AUTH);

	}

	@Then("User validate response First name should be string type")
	public void user_validate_response_first_name_should_be_string_type() {
		response.then().body("firstName", Matchers.instanceOf(String.class));

	}

	@Then("User validate response Content type should be {string}")
	public void user_validate_response_content_type_should_be(String contentType) {
		response.then().header("Content-Type", Matchers.containsString(contentType));

	}

	@Then("User validate response json schema")
	public void user_validate_response_json_schema() throws FileNotFoundException {
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/test/resources/schema/EmployeeJsonSchema.json");
		response.then().body(JsonSchemaValidator.matchesJsonSchema(fis));

	}

}
