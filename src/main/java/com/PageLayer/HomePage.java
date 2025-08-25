package com.PageLayer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	//This is design pattern of Page object model using PageFactory method 
	
	WebDriver driver;
	
	@FindBy(xpath="//input[@id='pincodeInput']")
	WebElement pincodefield;
	
	@FindBy(xpath="//div[contains(text(),'Mahimna Society, Raghukul Society, Ganesh Nagar, Karvenagar, Pune, Maharashtra, India')]")
	WebElement pinaddfield;
	
	@FindBy(xpath="//button[contains(text(),'CONFIRM LOCATION')]")
	WebElement confirmfield;
	
	@FindBy(xpath="//input[@type='text' and @class='search_searchInput__YlEPv']")
	WebElement searchboxfield;
	
	
	@FindBy(xpath="//button[@type='button' and contains(text(),'Search')]")
	WebElement searchbutton;
	
	@FindBy(xpath="//div[contains(text(),'Borosil Stainless Steel Hydra Go Sports Bottle - Black : 600 ml')]")
	WebElement searchresult;
	
	@FindBy(xpath="//label[@class='cart-action_action-label__iNzbC']")
	WebElement addcart;
	
	@FindBy(xpath="//span[@class='header_amountCntr__S6Hyp']")
	WebElement cartbutton;
	
	@FindBy(xpath="//button[contains(text(),'View Full Cart')]")
	WebElement viewcartbutton;
	
	@FindBy(xpath="//button[contains(text(),'Proceed to checkout')]")
	WebElement proceed;
	
	 public HomePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	public void homepage(String pincode, String productname) throws InterruptedException {
		
		pincodefield.sendKeys(pincode);
		Thread.sleep(5000);	
		
		
		pinaddfield.click();
		Thread.sleep(5000);
		
		confirmfield.click();
		Thread.sleep(5000);
		
		searchboxfield.sendKeys(productname);
		Thread.sleep(5000);
		
		searchbutton.click();
		Thread.sleep(5000);
		
		searchresult.click();
		Thread.sleep(5000);
		
		addcart.click();
		Thread.sleep(5000);
		
		cartbutton.click();
		Thread.sleep(5000);
		
		viewcartbutton.click();
		Thread.sleep(5000);
		
		proceed.click();
		Thread.sleep(5000);
		
		
	}	
}
