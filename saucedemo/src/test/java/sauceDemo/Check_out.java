package sauceDemo;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;
import generic_FileUtilities.Property_files;
import generic_FileUtilities.WebDriver_utility;
import object_repository_POM.Cart_page;
import object_repository_POM.Check_out_page;
import object_repository_POM.Product_page;

@Listeners(listeners_utility.ListenersImplementation.class)
public class Check_out extends BaseClass {
	
	@Test(groups="smoke")
	public void check_out() throws IOException, InterruptedException
	{
		Property_files pobj = new Property_files();
		String fn=pobj.get_commonData("fn");
		String ln=pobj.get_commonData("ln");
		String pincode=pobj.get_commonData("pincode");
		
		Product_page productobj= new Product_page(d);
		productobj.getAddToCart_btn().click();
		Reporter.log("product added to cart...",true);
		
		productobj.getCart_icon().click();
		Reporter.log("clicked on cart-icon",true);
		
		Cart_page cart_obj = new Cart_page(d);
		cart_obj.getCheckout_btn().click();
		Reporter.log("clicked on check-out butten",true);
		
		Thread.sleep(2000);
		
		Check_out_page cop = new Check_out_page(d);
		cop.getFn().sendKeys("fn");
		cop.getLn().sendKeys("ln");
		cop.getPincode().sendKeys("pincode");
		Reporter.log("check-out page text-fields are filled..",true);
		
		cop.getCntine_btn().click();
		Reporter.log("clicked on check-out continue button",true);
		cop.getFnsh_btn().click();
		Reporter.log("check-out finished",true);
		
		//code modifieded
	}
}
