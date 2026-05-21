package com.reader;

import java.io.FileInputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonReader {

	/*
	 * Creates a shared ObjectMapper. only one mapper needed improves performance
	 * reusable across framework
	 */
	private static ObjectMapper mapper;

	// Executes once when class loads.
	static {
		mapper = new ObjectMapper();
	}

	// Converts Java object(POJO) into JSON string.
	public static String serialization(Object objectName) {
		try {
			return mapper.writeValueAsString(objectName);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}

	// Converts JSON file into Java object(POJO).
	//<T> T Makes method reusable for any class.
	public static <T> T deSerialization(String payloadPath, Class<T> t) {
		try {
			FileInputStream fis = new FileInputStream(payloadPath);
			return mapper.readValue(fis, t);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}

}
