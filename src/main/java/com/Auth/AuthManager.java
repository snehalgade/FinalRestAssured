package com.Auth;

import com.reader.PropertyReader;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthManager {
	private static String accessToken;
	private static long expiryTime;

	public static RequestSpecification setAuthType(RequestSpecification reqspec, AuthType authType) {
		switch (authType) {
		case NO_AUTH:
			return reqspec;
		case BASIC_AUTH:
			return reqspec.auth().basic(PropertyReader.getProperty("ADMIN_USERNAME"),
					PropertyReader.getProperty("ADMIN_PASSWORD"));
		case DIGEST_AUTH:
			return reqspec.auth().digest(PropertyReader.getProperty("DIGEST_ADMIN_USERNAME"),
					PropertyReader.getProperty("DIGEST_ADMIN_PASSSWORD"));
		case BEARER_TOKEN:
			return reqspec.header("Authorization", "Bearer " + PropertyReader.getProperty("BEARER_TOKEN"));
		case OAUTH2:
			accessToken = generateAccessToken();
			// preemptive() Sends token immediately without waiting for 401 challenge.
			return reqspec.auth().preemptive().oauth2(accessToken);
		default:
			throw new RuntimeException("Enter valid Authentication types");

		}
	}

	private static String generateAccessToken() {
		if (accessToken != null && System.currentTimeMillis() < expiryTime) {
			return accessToken;
		}
		Response response = RestAssured.given().baseUri(PropertyReader.getProperty("AUTHENTICATION_SERVER_URL"))
				.formParam("grant_type", "password")
				.formParam("username", PropertyReader.getProperty("CLIENT_APP_USERNAME"))
				.formParam("password", PropertyReader.getProperty("CLIENT_APP_PASSWORD"))
				.formParam("client_id", PropertyReader.getProperty("CLIENT_ID"))
				.formParam("client_secret_id", PropertyReader.getProperty("CLIENT_SECRET_ID"))
				.formParam("scope", PropertyReader.getProperty("scope")).when().post().then().extract().response();

		accessToken = response.jsonPath().getString("access_token");
		long expiryTimeRemains = response.jsonPath().getLong("expires_in");

		expiryTime = System.currentTimeMillis() + expiryTimeRemains;

		return accessToken;
	}

}
