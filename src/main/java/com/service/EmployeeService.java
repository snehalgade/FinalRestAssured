package com.service;

import com.Auth.AuthType;
import com.client.BaseClient;
import com.endpoints.EmployeeRoute;
import com.payload.EmployeePayload;

import io.restassured.response.Response;

public class EmployeeService {
	public static Response postEmployeeservice(AuthType authType) {
		return BaseClient.post(authType, EmployeePayload.employeePostPayload(), EmployeeRoute.CREATE_EMPLOYEE);
	}

}
