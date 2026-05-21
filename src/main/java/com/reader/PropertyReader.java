package com.reader;

import java.io.FileInputStream;
import java.util.Properties;

import com.constant.ConfigPath;
import com.exception.PropertyNotfoundException;

import jakarta.xml.bind.PropertyException;

public class PropertyReader {

	private static Properties prop; //Creates a single shared Properties object.config should load once and be shared everywhere.
	//A static block executes automatically once when the class loads.
	static {
		prop = new Properties();
		try {
			FileInputStream fis = new FileInputStream(ConfigPath.QA_CONFIG_PATH);
			prop.load(fis);
		} catch (Exception e) {

			e.printStackTrace();
			throw new PropertyNotfoundException("Property file not found");
		}

	}

	public static String getProperty(String key) {
		return prop.getProperty(key); //fetch property values.
	}

}
