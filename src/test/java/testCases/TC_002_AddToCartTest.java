package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddItemsToCart;
import pageObjects.LoginPageSauceDemo;
import testBase.BaseClass;

public class TC_002_AddToCartTest extends BaseClass {

	
	@Test (groups= {"Sanity","Master"})
	public void verify_AddToCart() {
		

		logger.info("*****Starting TC_002_AddToCartTest *****");
		logger.debug("capturing application debug logs....");
		
		try {
			
			//Login Page
			
			LoginPageSauceDemo lp = new LoginPageSauceDemo(driver);
			logger.info("Entering valid username and password..");
			
			lp.setUserName(p.getProperty("username"));
			lp.setpwd(p.getProperty("password"));
			lp.loginbtn();
			logger.info("clicked on login button..");
					
			
			// Adding Products to cart
			
			AddItemsToCart atc = new AddItemsToCart(driver);
			
			logger.info("Clicking on Backpack, BikeLight and TShirt");
			atc.clickBackpack();
			atc.clickBikeLight();
			atc.clickTShirt();
			
			boolean cartBadgeExist = atc.CartItemsExist();
			Assert.assertEquals(cartBadgeExist, true,"Test failed");
			
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("**** Finished TC_002_AddToCartTest  ****");
		
		
		
	}
	
}
