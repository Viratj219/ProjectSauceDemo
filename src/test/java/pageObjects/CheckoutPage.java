package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage{

	public CheckoutPage(WebDriver driver) {
		super(driver);
		}
	
	//Elements/Locators
	@FindBy(xpath="//span[@class='title']")
	WebElement checkoutMsg;
	
	@FindBy(xpath="//input[@id='first-name']")
	WebElement firstName;
	
	@FindBy(xpath="//input[@id='last-name']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@id='postal-code']")
	WebElement zip_PostalCode;
	
	@FindBy(xpath="//input[@id='continue']")
	WebElement continuebtn;
	
	@FindBy(xpath="//button[@id='cancel']")
	WebElement cancelbtn;
	
	//Methods for Checkout Page
	
	public boolean CheckoutInformation() {
		try {
			return(checkoutMsg.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public void EnterFirstName(String fname) {
		firstName.sendKeys(fname);
	}
	
	public void EnterLastName(String lname) {
		lastName.sendKeys(lname);
	}
	
	public void EnterZipCode(String code) {
		zip_PostalCode.sendKeys(code);
	}
	
	public void ContinueCheckout() {
		continuebtn.click();
	}
	
	public void CancelCheckout() {
		cancelbtn.click();
	}
}
