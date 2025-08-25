package com.PageLayer;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class AllcategoriesPage {
	
	//This is design pattern of Page object model using PageFactory method 
	
		WebDriver driver;
		
		@FindBy(xpath="//input[@id='pincodeInput']")
		WebElement pincodefield;
		
		@FindBy(xpath="//div[contains(text(),'Mahimna Society, Raghukul Society, Ganesh Nagar, Karvenagar, Pune, Maharashtra, India')]")
		WebElement pinaddfield;
		
		@FindBy(xpath="//button[contains(text(),'CONFIRM LOCATION')]")
		WebElement confirmfield;
		
		@FindBy(xpath="//span[@class='categories-header_listStaticItemLink__nv212']")
		WebElement allcategoriesfield;
		
		@FindBy(xpath="//div[contains(text(),'Biscuits & Cookies')]")
		WebElement categoryfield;
		
		
		//@FindBy(xpath="//div[contains(text(),'Britannia Good Day Cashew Cookies : 600 gms')]")
		//WebElement product;
		
		@FindBy(xpath="//div[@title=\"Britannia Good Day Cashew Cookies : 565 g\"]")
		WebElement productselected;
		
		@FindBy(xpath="//label[@class='cart-action_action-label__iNzbC' and contains(text(),'ADD TO CART')]")
		WebElement addtocart;
		
		@FindBy(xpath="//span[@class='header_amountCntr__S6Hyp']")
		WebElement cart;
		
		@FindBy(xpath="//button[contains(text(),'View Full Cart')]")
		WebElement viewcartbttn;
		
		
	//	@FindBy(xpath="//button[contains(text(),'Proceed to checkout')]")
		//WebElement proceedbttn;
		
		
		 public AllcategoriesPage(WebDriver driver) {
		        this.driver = driver;
		        PageFactory.initElements(driver, this);
		    }
		 
		 public void allcategoriespage1(String pincode2) throws InterruptedException {
				
				pincodefield.sendKeys(pincode2);
				Thread.sleep(5000);	
				
				
				pinaddfield.click();
				Thread.sleep(5000);
				
				confirmfield.click();
				Thread.sleep(5000);
		 
			 
			 allcategoriesfield.click();
				Thread.sleep(5000);
				
				categoryfield.click();
				Thread.sleep(5000);
		 
		 
		
				//product.click();
				//Thread.sl
				
				productselected.click();
				Thread.sleep(5000);
		 
		 
		
				addtocart.click();
				Thread.sleep(5000);
				
				cart.click();
				Thread.sleep(5000);
				
				viewcartbttn.click();
				Thread.sleep(5000);
				
		 	//proceedbttn.click();
				//Thread.sleep(5000);

}
}

