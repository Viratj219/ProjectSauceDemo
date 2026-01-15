package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddItemsToCart;
import pageObjects.InsideCart;
import pageObjects.LoginPageSauceDemo;
import testBase.BaseClass;

public class TC_003_InsideCartTest extends BaseClass{
		
	@Test (groups= {"Sanity","Master"})
	public void verify_Inside_Cart() {
		

		logger.info("*****Starting TC_003_InsideCartTest *****");
		logger.debug("capturing application debug logs....");
		
		try {
			
			//Login Page
			
			LoginPageSauceDemo lp = new LoginPageSauceDemo(driver);
			logger.info("Entering valid username and password..");
			
			lp.setUserName(p.getProperty("username"));
			lp.setpwd(p.getProperty("password"));
			lp.loginbtn();
			logger.info("clicked on login button..");
			
			// Items Page
			AddItemsToCart atc = new AddItemsToCart(driver);
			logger.info("Clicking on Backpack, BikeLight and TShirt");
			atc.clickBackpack();
			atc.clickBikeLight();
			atc.clickTShirt();
			
			
			
			Thread.sleep(3000);
			
			atc.ClickingCart();
			
			// Cart Page - Actual Validation
		
			InsideCart ic = new InsideCart(driver);
			
			boolean cartTitle = ic.yourCartMsg();
			Assert.assertEquals(cartTitle, true,"Test failed");
			
			logger.info("Clicking on CheckoutItems");
			ic.CheckoutItems();
			
			
			
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("**** Finished TC_003_InsideCartTest  ****");
		
		
		
	}
	
}
