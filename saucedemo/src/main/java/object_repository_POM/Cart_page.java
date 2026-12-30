package object_repository_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_page {
	
	public Cart_page(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}
	
	@FindBy(id="checkout")
	private WebElement checkout_btn;
	
	@FindBy(xpath="//button[text()='Remove']")
	private WebElement remv_btn;
	
	public WebElement getRemv_btn() {
		return remv_btn;
	}

	public WebElement getCheckout_btn() 
	{
		return checkout_btn;
	}

}
