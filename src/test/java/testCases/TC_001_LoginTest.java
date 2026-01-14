package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPageSauceDemo;
import pageObjects.MySauceAccountPage;
import testBase.BaseClass;

public class TC_001_LoginTest extends BaseClass {

	@Test (groups= {"Sanity","Master"})
	public void verify_login() {
		

		logger.info("*****Starting TC_001_LoginTest *****");
		logger.debug("capturing application debug logs....");
		
		try {
			//Login Page
			
			LoginPageSauceDemo lp = new LoginPageSauceDemo(driver);
			logger.info("Entering valid username and password..");
			
			lp.setUserName(p.getProperty("username"));
			lp.setpwd(p.getProperty("password"));
			lp.loginbtn();
			logger.info("clicked on login button..");
					
		// My Account Page
		
		MySauceAccountPage maas = new MySauceAccountPage(driver);
		
		boolean targetPage = maas.isMySauceAccountPageExists();
		Assert.assertEquals(targetPage, true,"Login failed");
		
		maas.Menu();
		maas.clickLogout();
	}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("**** Finished TC_001_LoginTest  ****");
	}
		
	
		
	}
	
	

