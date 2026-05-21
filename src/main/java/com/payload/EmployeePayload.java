package com.payload;

import com.constant.PayloadFilePath;
import com.pojo.EmployeePojo;
import com.reader.JsonReader;

public class EmployeePayload {
	public static String employeePostPayload()
	{
		EmployeePojo employee=JsonReader.deSerialization(PayloadFilePath.EMP_POST_PAYLOAD,EmployeePojo.class);
		return JsonReader.serialization(employee);
		
	}

}
