package object_repository_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_page {
	
	public Product_page(WebDriver d)
	{
		PageFactory.initElements(d, this);
	}

	@FindBy(xpath="//div[.='Sauce Labs Backpack']/ancestor::div[@class='inventory_item_description']//button[.='Add to cart']")
	private WebElement addToCart_btn;
	
	@FindBy(className="product_sort_container")
	private WebElement filter_select;
	
	@FindBy(className="shopping_cart_link")
	private WebElement cart_icon;

	
	public WebElement getAddToCart_btn() {
		return addToCart_btn;
	}

	public WebElement getFilter_select() {
		return filter_select;
	}

	public WebElement getCart_icon() {
		return cart_icon;
	}
}
