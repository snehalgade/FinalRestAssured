package com.baseApi;

import com.Auth.AuthManager;
import com.Auth.AuthType;
import com.reader.PropertyReader;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

//centralize common API configurations for every API test.
public class BaseApi {
	
	//Creates reusable request configuration.
	public static RequestSpecification getRequestSpecification(AuthType authtype)
	{
		
		RequestSpecification restSpec=
				new RequestSpecBuilder() //configure requests.
				.setBaseUri(PropertyReader.getProperty("BASE_URL"))
				.addFilter(new RequestLoggingFilter()) //Logs request details.
				.addFilter(new ResponseLoggingFilter()) //Logs API response.
				.addHeader("Content-Type","application/json")
				.setRelaxedHTTPSValidation()
				.build();
		return AuthManager.setAuthType(restSpec, authtype);
		
	}
	public static ResponseSpecification getResponseSpecification()
	{
		return new ResponseSpecBuilder()
				.expectStatusCode(201)
				.expectContentType("application/json")
				.build();
	}

}
