package com.TestLayer;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.PageLayer.AllcategoriesPage;
import com.PageLayer.HomePage;
import com.UtilLayer.ConfigReader;


public class AllcategoriesPageTest extends BaseTest {
	
	@Test
	 public void allcategoriespagetest() throws InterruptedException {
		AllcategoriesPage ap=new AllcategoriesPage(driver);
		ap.allcategoriespage1(ConfigReader.getProperty("pincode2"));
	}
	
	

}
