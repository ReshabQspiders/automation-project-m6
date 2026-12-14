package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingProperty {

	public static void main(String[] args) throws IOException {
		//Converting the property file in java understandable format
		File file=new File
		("./src/test/resources/common_data/login.properties");
		//Introducting the file to the input stream
		FileInputStream fis=new FileInputStream(file);
		//Create the object of Properties Class to read the data
		Properties property=new Properties();
		//Load the input stream into Properties Object
		property.load(fis);
		//Read the data using keys
		String BrowserName = property.getProperty("browser");
		String url = property.getProperty("applicationUrl");
		String validEmail = property.getProperty("email");
		String validPassword = property.getProperty("password");
		//Printing the data
		System.out.println("Browser Name is: "+BrowserName);
		System.out.println("Application url is: "+url);
		System.out.println("Email is: "+validEmail);
		System.out.println("Password Name is: "+validPassword);
		


	}

}
