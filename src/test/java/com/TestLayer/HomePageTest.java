package com.TestLayer;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.PageLayer.HomePage;
import com.UtilLayer.ConfigReader;


public class HomePageTest extends BaseTest {
	
	@Test
	 public void homepagetest() throws InterruptedException {
		HomePage hp=new HomePage(driver);
		hp.homepage(ConfigReader.getProperty("pincode"), ConfigReader.getProperty("productname"));
	}
	
	

}
