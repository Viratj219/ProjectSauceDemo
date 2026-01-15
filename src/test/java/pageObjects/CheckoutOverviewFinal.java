package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutOverviewFinal extends BasePage{

	public CheckoutOverviewFinal(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath="//span[@class='title']")
	WebElement checkoutOverview;
		
	@FindBy(xpath="//div[@class='cart_list']")
	WebElement qTYDescriptions;
	
	@FindBy(xpath="//div[normalize-space()='Payment Information:']")
	WebElement paymentInformation;
	
	@FindBy(xpath="//div[normalize-space()='Shipping Information:']")
	WebElement shippingInformation;
	
	@FindBy(xpath="//div[normalize-space()='Price Total']")
	WebElement priceTotal;
	
	@FindBy(xpath="//div[@class='summary_subtotal_label']")
	WebElement itemTotal;
	
	@FindBy(xpath="//div[@class='summary_tax_label']")
	WebElement tax;
	
	@FindBy(xpath="//div[@class='summary_total_label']")
	WebElement totalfinalAmount;
	
	@FindBy(xpath="//button[@id='cancel']")
	WebElement cancelbtn;
	
	@FindBy(xpath="//button[@id='finish']")
	WebElement finishbtn;
	
	
	public boolean CheckoutOverview() {
		try {
			return(checkoutOverview.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean QuantityDescriptions() {
		try {
			return(qTYDescriptions.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean PaymentInformation() {
		try {
			return(paymentInformation.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean ShippingInformation() {
		try {
			return(shippingInformation.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean PriceTotal() {
		try {
			return(priceTotal.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean ItemTotal() {
		try {
			return(itemTotal.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean taxTotal() {
		try {
			return(tax.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public boolean totalAmountAfterTax() {
		try {
			return(totalfinalAmount.isDisplayed());
		}catch(Exception e) {
			return(false);
		}
	}
	
	public void Cancelbtn() {
		cancelbtn.click();
	}
	
	public void Finishbtn() {
		finishbtn.click();
	}
	
}
