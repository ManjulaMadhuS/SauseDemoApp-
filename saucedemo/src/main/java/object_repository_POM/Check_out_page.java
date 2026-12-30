package object_repository_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Check_out_page {
	
	public Check_out_page(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}
	
	@FindBy(id="first-name")
	private WebElement fn;
	
	@FindBy(id="last-name")
	private WebElement ln;
	
	@FindBy(id="postal-code")
	private WebElement pincode;
	
	@FindBy(id="continue")
	private WebElement cntine_btn;
	
	@FindBy(id="finish")
	private WebElement fnsh_btn;
	

	public WebElement getFnsh_btn() {
		return fnsh_btn;
	}

	public WebElement getFn() {
		return fn;
	}

	public WebElement getLn() {
		return ln;
	}

	public WebElement getPincode() {
		return pincode;
	}

	public WebElement getCntine_btn() {
		return cntine_btn;
	}

}
