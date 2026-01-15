package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddItemsToCart;
import pageObjects.CheckoutPage;
import pageObjects.InsideCart;
import pageObjects.LoginPageSauceDemo;
import testBase.BaseClass;

public class TC_004_CheckoutTest extends BaseClass {

	
	@Test (groups= {"Sanity","Master"})
	public void verify_checkout_information() {
		

		logger.info("*****Starting TC_004_CheckoutTest *****");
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
			ic.CheckoutItems();
			
			// CheckOut Page, Actual Validation
			
			CheckoutPage cp = new CheckoutPage(driver);
			
			boolean cpheader = cp.CheckoutInformation();
			Assert.assertEquals(cpheader, true,"Test failed");
			
			Thread.sleep(3000);
			
			logger.info("**** Entering First Name, Last Name and zip code  ****");
			cp.EnterFirstName(randomeString().toUpperCase());
			cp.EnterLastName(randomeString().toUpperCase());
			cp.EnterZipCode(randomeNumber());
			
			Thread.sleep(3000);
			
			logger.info("**** Clicking on Checkout  ****");
			cp.ContinueCheckout();
			
			
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("**** Finished TC_004_CheckoutTest  ****");
	}
	
	
}
