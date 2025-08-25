package com.TestLayer;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.PageLayer.HomePage;
import com.PageLayer.RegisterPage;
import com.UtilLayer.ConfigReader;


public class RegisterPageTest extends BaseTest {
	
	@Test
	 public void registerpagetest() throws InterruptedException {
		RegisterPage rp=new RegisterPage(driver);
		rp.registerpage(ConfigReader.getProperty("pincode1"), ConfigReader.getProperty("mobnumber"));
	}
	
	

}
