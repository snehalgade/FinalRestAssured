package com.client;

import java.util.Map;

import com.Auth.AuthType;
import com.baseApi.BaseApi;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class BaseClient {
	 
	public static Response post(AuthType authType,String requestPayload,String endpoints)
	{
		//System.out.println("Request Body: " + requestPayload);
		return RestAssured
				.given()
					.spec(BaseApi.getRequestSpecification(authType))
					.body(requestPayload)
					
				.when()
					.post(endpoints)
				.then()
					.spec(BaseApi.getResponseSpecification())
					.extract()
					.response();
	}
	public static Response post(AuthType authType,Map<String,Object> pathparams,Map<String,Object> queryParams,String requestPayload,String endpoints)
	{
		
		if(pathparams!=null)
		{
			return RestAssured
					.given()
						.spec(BaseApi.getRequestSpecification(authType))
						.pathParams(pathparams)
						.body(requestPayload)
					.when()
						.post(endpoints)
					.then()
						.spec(BaseApi.getResponseSpecification())
						.extract()
						.response();
		}
		if(queryParams!=null)
		{	
			return RestAssured
					.given()
						.spec(BaseApi.getRequestSpecification(authType))
						.queryParams(queryParams)
						.body(requestPayload)
					.when()
						.post(endpoints)
					.then()
						.spec(BaseApi.getResponseSpecification())
						.extract()
						.response();
		}	

		return null;
		
	}

}
