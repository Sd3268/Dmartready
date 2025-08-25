package com.UtilLayer;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

  public class ConfigReader {
	private static Properties properties;
	static {
		try {
			
			File f= new File("C:\\Users\\admin\\eclipse-workspace\\testNG\\Dmartready\\src\\test\\resources\\env.properties");
			FileInputStream fis= new FileInputStream(f);
			properties=new Properties();
			properties.load(fis);
		} catch(IOException e) {
			throw new RuntimeException("Failed to load env.properties file: "+e.getMessage());
		}
	}
	public static String getProperty(String key) {
		return properties.getProperty(key);
	}
}
