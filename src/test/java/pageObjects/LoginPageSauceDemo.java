package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageSauceDemo extends BasePage {
	
	//Invoking the constructor
	public LoginPageSauceDemo(WebDriver driver) {
		super(driver);
	}
	
	//Elements
	
	@FindBy(xpath="//input[@id='user-name']")
	WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@id='login-button']")
	WebElement loginbutton;
	
	
	
	//Methods
	
	public void setUserName(String user){
		username.sendKeys(user);
	}
	
	public void setpwd(String pwd){
		password.sendKeys(pwd);
	}
	
	public void loginbtn(){
		loginbutton.click();
	}
	
}
