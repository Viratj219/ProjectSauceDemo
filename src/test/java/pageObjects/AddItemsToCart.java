package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class AddItemsToCart extends BasePage {

	public AddItemsToCart(WebDriver driver) {
			super(driver);
		}

	//Elements
	
	
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")
	WebElement addToCartBackpack;
	
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bike-light']")
	WebElement addToCartBikeLight;
	
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']")
	WebElement addToCartTShirt;
	
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement cartIcon;
	
	@FindBy(xpath="//span[@class='shopping_cart_badge']")
	WebElement cardBadge; 
	
	//span[@class='shopping_cart_badge'] - This is for Add to card number of items
	//a[@class='shopping_cart_link'] - This is link to go to cart
	
	
	public void clickBackpack() {
		addToCartBackpack.click();
	}
	
	public void clickBikeLight() {
		addToCartBikeLight.click();
	}
	
	public void clickTShirt() {
		addToCartTShirt.click();
	}
	
	
	public boolean CartItemsExist() {
		try {
			return(cardBadge.isDisplayed());
		}catch( Exception e) {
			return(false);
		}
	}

	public void ClickingCart() {
		cartIcon.click();
	}
}
	
	

