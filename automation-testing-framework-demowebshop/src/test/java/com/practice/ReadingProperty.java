package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingProperty 
{
	public static void main(String[] args) throws IOException 
	{
		// converting the property file in java understandable format
		File file = new File("./src/test/resources/common_data/login.properties");
		// introducing the file to the input stream
		FileInputStream fis = new FileInputStream(file);
		// create the object of properties class
		Properties property = new Properties();
		// Lode the input stream into Properties object
		property.load(fis);
		// read the data using keys
		String BrowserName = property.getProperty("Browser");
		String url = property.getProperty("ApplicationUrl");
		String validemail = property.getProperty("Email");
		String validpass = property.getProperty("Password");
		// Printing the data
		System.out.println("Browser name is: "+BrowserName);
		System.out.println("app url is: "+url);
		System.out.println("Email: "+validemail);
		System.out.println("pass: "+validpass);
		
	}
}
