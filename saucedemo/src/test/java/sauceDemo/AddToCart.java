package sauceDemo;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import object_repository_POM.Product_page;

@Listeners(listeners_utility.ListenersImplementation.class)
public class AddToCart extends BaseClass {
	
	@Test(groups="smoke")
	public void addToCart()
	{
		Reporter.log("add to cart started...",true);
		Product_page product_obj = new Product_page(d);
		
		product_obj.getAddToCart_btn().click();
		Reporter.log("product added to cart...",true);
		
		product_obj.getCart_icon().click();
		Reporter.log("clicked on cart-icon to see the producted added to cart",true);

		//code is updated
	}

}
