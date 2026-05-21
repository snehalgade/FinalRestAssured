package com.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class EmployeePojo {
	@JsonProperty(value = "firstName")
	private String firstName;
	
	@JsonProperty(value = "lastName")
	private String lastName;
	
	@JsonProperty(value = "address")
	private String address;
	
	@JsonProperty(value = "email")
	private String email;
	
	@JsonProperty(value = "mobileNumber")
	private long mobileNumber;
}
