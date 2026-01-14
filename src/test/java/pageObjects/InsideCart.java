package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsideCart extends BasePage {

	public InsideCart(WebDriver driver) {
		super(driver);
	}
	
	//Elements
	
	@FindBy(xpath="//span[@class='title']")
	WebElement MsgYourCart;
	
	@FindBy(xpath="//button[@id='continue-shopping']")
	WebElement continueShopping;
	
	@FindBy(xpath="//button[@id='checkout']")
	WebElement checkout;
		
	public boolean yourCartMsg() {
		try {
			return(MsgYourCart.isDisplayed());
		}catch(Exception e) {
			return(false);
		}}
		
	public void ContinueShopping() {
		continueShopping.click();
	}
		
	public void CheckoutItems() {
		checkout.click();
	}
	
	
}
