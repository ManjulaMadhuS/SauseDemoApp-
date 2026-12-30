package generic_FileUtilities;

import org.openqa.selenium.WebDriver;

public class WebDriver_utility {
	
//	WebDriver d;
	
	public void alert(WebDriver d)
	{
		d.switchTo().alert().accept();
	}

}
