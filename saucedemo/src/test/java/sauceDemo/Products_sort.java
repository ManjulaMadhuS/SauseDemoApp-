package sauceDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClass.BaseClass;

@Listeners(listeners_utility.ListenersImplementation.class)
public class Products_sort extends BaseClass
{
	@Test(groups="regression")
	public void sort_product()
	{
		WebElement ele = d.findElement(By.xpath("//select[@class='product_sort_container']"));
		Select sel = new Select(ele);
		sel.selectByVisibleText("Price (low to high)");
		Reporter.log("product sorted in low-high price order",true);
	}
}
