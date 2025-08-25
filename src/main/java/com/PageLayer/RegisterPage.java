package com.PageLayer;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class RegisterPage {

	//This is design pattern of Page object model using PageFactory method 
	
		WebDriver driver;
		
		@FindBy(xpath="//input[@id='pincodeInput']")
		WebElement pincodefield;
		
		@FindBy(xpath="//div[contains(text(),'Mahimna Society, Raghukul Society, Ganesh Nagar, Karvenagar, Pune, Maharashtra, India')]")
		WebElement pinaddfield;
		
		@FindBy(xpath="//button[contains(text(),'CONFIRM LOCATION')]")
		WebElement confirmfield;
		
		@FindBy(xpath="//button[@type='button' and @title='SignIn / Register']")
		WebElement registerbttn;
		
		@FindBy(xpath="//input[@name='mobileNumber']")
		WebElement number;
		
		@FindBy(xpath="//button[contains(text(),'Continue')]")
		WebElement continuebttn;
		
		@FindBy(xpath="//input[@class='MuiInputBase-input MuiOutlinedInput-input common_field-input___2g5E mui-style-1x5jdmq']")
		WebElement otp;
		
		@FindBy(xpath="//button[contains(text(),'VERIFY OTP')]")
		WebElement otp_verify;
		
		public RegisterPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
		
		public void registerpage(String pincode1,String mobnumber) throws InterruptedException {
			pincodefield.sendKeys(pincode1);
			Thread.sleep(5000);	
			
			
			pinaddfield.click();
			Thread.sleep(5000);
			
			confirmfield.click();
			Thread.sleep(5000);
			
			registerbttn.click();
			Thread.sleep(5000);
			
			number.sendKeys(mobnumber);
			Thread.sleep(1000);
			
			continuebttn.click();
			Thread.sleep(5000);
			
			otp.click();
			Thread.sleep(5000);
			
			otp_verify.click();
			Thread.sleep(3000);
			
		}
		
		
		
}
