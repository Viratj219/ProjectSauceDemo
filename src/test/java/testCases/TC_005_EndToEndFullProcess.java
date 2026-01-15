package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddItemsToCart;
import pageObjects.CheckoutOverviewFinal;
import pageObjects.CheckoutPage;
import pageObjects.InsideCart;
import pageObjects.LoginPageSauceDemo;
import pageObjects.OrderComplete;
import testBase.BaseClass;


public class TC_005_EndToEndFullProcess extends BaseClass{
	
	@Test(groups= {"Sanity","Master","Regression"})
	public void verify_EndToEndProcess() {
		
		logger.info("*****Starting TC_005_EndtoEndFullProcess *****");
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
			
			// CheckOut Page
			
			CheckoutPage cp = new CheckoutPage(driver);
			
			Thread.sleep(3000);
			
			logger.info("**** Entering First Name, Last Name and zip code  ****");
			cp.EnterFirstName(randomeString().toUpperCase());
			cp.EnterLastName(randomeString().toUpperCase());
			cp.EnterZipCode(randomeNumber());
			
			Thread.sleep(3000);
			
			logger.info("**** Clicking on Checkout  ****");
			cp.ContinueCheckout();
			
			CheckoutOverviewFinal cof = new CheckoutOverviewFinal(driver);
			
			logger.info("**** Validating Messages displayed  ****");
			boolean finalcheckoutmsg = cof.CheckoutOverview();
			Assert.assertEquals(finalcheckoutmsg, true,"Test failed");
			
			boolean overallitemsdescription = cof.QuantityDescriptions();
			Assert.assertEquals(overallitemsdescription, true,"Test failed");
			
			boolean PaymentInformationmsg = cof.PaymentInformation();
			Assert.assertEquals(PaymentInformationmsg, true,"Test failed");
			
			boolean ShippingInformationmsg = cof.ShippingInformation();
			Assert.assertEquals(ShippingInformationmsg, true,"Test failed");
			
			boolean PriceTotalmsg = cof.PriceTotal();
			Assert.assertEquals(PriceTotalmsg, true,"Test failed");
			
			boolean itemsTotalmsg = cof.ItemTotal();
			Assert.assertEquals(itemsTotalmsg, true,"Test failed");
			
			boolean taxTotal = cof.taxTotal();
			Assert.assertEquals(taxTotal, true,"Test failed");
			
			boolean FinalTotalPriceAfterTax = cof.totalAmountAfterTax();
			Assert.assertEquals(FinalTotalPriceAfterTax, true,"Test failed");
			
			
			Thread.sleep(3000);
			
			logger.info("**** Clicking on Finish Button   ****");
			cof.Finishbtn();
			
			// OrderComplete Page, Final Validation
			
			OrderComplete oc = new OrderComplete(driver);
			
			boolean CheckoutCompleteMsg = oc.CheckoutComplete();
			Assert.assertEquals(CheckoutCompleteMsg, true,"Test failed");
			
			logger.info("**** Validating Order confirmation Message   ****");
			String OrderConfirmMsg = oc.ThankYouMsg();
			Assert.assertEquals(OrderConfirmMsg, "Thank you for your order!");
					
			boolean Dispatchedmsg = oc.OrderShippedandDispatched();
			Assert.assertEquals(Dispatchedmsg, true,"Test failed");
			
			
			logger.info("**** Clicking on OpenMenu Button   ****");
			oc.OpenMenu();
			
			logger.info("**** Clicking on Logout Button   ****");
			oc.Logout();
			
			
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("**** Finished TC_005_EndToEndProcessTest Completed  ****");
		
		
	}
	
}
