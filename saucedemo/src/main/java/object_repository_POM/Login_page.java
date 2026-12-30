package object_repository_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
	
	public Login_page(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}

	@FindBy(id="user-name")
	private WebElement un;
	
	@FindBy(id="password")
	private WebElement pwd;
	
	@FindBy(id="login-button")
	private WebElement login_btn;

	public WebElement getUn() {
		return un;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getLogin_btn() {
		return login_btn;
	}
}
