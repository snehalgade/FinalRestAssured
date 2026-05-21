package com.endpoints;

public interface EmployeeRoute {
	public static final String CREATE_EMPLOYEE = "/employees";
	public static final String GET_ALL_EMPLOYEE = "/employees";
	public static final String GET_EMPLOYEE_AS_PER_ID = "/employees/{id}";
	public static final String UPDATE_EMPLOYEE_AS_PER_ID = "/employees/{id}";
	public static final String DELETE_EMPLOYEE_AS_PER_ID = "/employees/{id}";

}
