package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderComplete extends BasePage {

	public OrderComplete(WebDriver driver) {
		super(driver);
		}
	

	@FindBy(xpath="//span[@class='title']")
	WebElement checkoutComplete;
	
	@FindBy(xpath="//h2[normalize-space()='Thank you for your order!']")
	WebElement thankYouForYourOrder;
	
	@FindBy(xpath="//div[@class='complete-text']")
	WebElement yourOrderHasBeenDispatched;
	
	@FindBy(xpath="//button[@id='back-to-products']")
	WebElement backHomebtn;
	

	@FindBy(xpath="//button[@id='react-burger-menu-btn']")
	WebElement openMenu;
	
	@FindBy(xpath="//a[@id='logout_sidebar_link']")
	WebElement logoutbtn;
		
	
	public boolean CheckoutComplete() {
		try {
			return(checkoutComplete.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public String ThankYouMsg() {
		try {
			return(thankYouForYourOrder.getText());
		}catch(Exception e) {
			return("Message is not Correct");
		}
	}
	
	public boolean OrderShippedandDispatched() {
		try {
			return(yourOrderHasBeenDispatched.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public void BackHomeButton() {
		backHomebtn.click();
	}
	
	public void OpenMenu() {
		openMenu.click();
	}
	
	public void Logout() {
		logoutbtn.click();
	}
}
