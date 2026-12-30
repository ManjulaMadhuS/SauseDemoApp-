package sauceDemo;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import object_repository_POM.Cart_page;
import object_repository_POM.Product_page;

@Listeners(listeners_utility.ListenersImplementation.class)
public class RemoveFromWL extends BaseClass {
	
	@Test(groups="regression")
	public void rem_frm_wl()
	{
		Product_page pp = new Product_page(d);
		Cart_page cp= new Cart_page(d);
		
		
		pp.getAddToCart_btn().click();
		Reporter.log("product added to cart",true);
		
		pp.getCart_icon().click();
		Reporter.log("clicked on cart-icon",true);
		
		cp.getRemv_btn().click();
		Reporter.log("product removed from cart",true);
	}

}
