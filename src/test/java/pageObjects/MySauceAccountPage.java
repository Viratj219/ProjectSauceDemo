package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MySauceAccountPage extends BasePage {

	public MySauceAccountPage(WebDriver driver){
		super(driver);
	}
	

	@FindBy(xpath="//div[@class='app_logo']")
	WebElement msgHeading;
	
	@FindBy(xpath="//button[@id='react-burger-menu-btn']")
	WebElement openMenu;
	
	@FindBy(xpath="//a[@id='logout_sidebar_link']")
	WebElement logout;
	
	public boolean isMySauceAccountPageExists() // MyAccount Page heading display status
	{
		try {
			return(msgHeading.isDisplayed());
		} catch( Exception e) {
			return(false);
		}
	}
		public void Menu() {
			openMenu.click();
		}
		
		
		public void clickLogout() {
			logout.click();
		}
		
	
}
