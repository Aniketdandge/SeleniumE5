package com.crm.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFile {
	public static String propertiesFile(String key) throws IOException {
		//create object for properties class
				Properties prop = new Properties();
				FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\PropertyFiles\\config.properties");
				prop.load(fis);
				String data = prop.getProperty(key);
		return data;
	}
}
