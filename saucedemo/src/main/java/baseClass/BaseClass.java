package baseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import generic_FileUtilities.Property_files;
import object_repository_POM.Login_page;

public class BaseClass {
	public WebDriver d;
	public static WebDriver sd;
	Property_files pobj = new Property_files();
	
	@BeforeSuite()
	public void beforesuit()
	{
		Reporter.log("DB configuration");
	}
	
	@Parameters("BROWSER")
	@BeforeClass(groups={"smoke","regression"})
	public void beforeclass(@Optional("chrome") String BROWSER) throws IOException
	{
		String url = pobj.get_commonData("url");
		ChromeOptions options = new ChromeOptions();
	 //non of these worked - because it will try to change the chrome setting..but it can't
	    options.addArguments("--disable-notifications");
	    options.addArguments("--disable-popup-blocking");
     //with respect to this - it uses new fresh-chrome with 0 saved pwd.
	    options.addArguments("--guest");
	      
	    //launching the browser
	     String browser=BROWSER;
	    
	     if(browser.equals("chrome"))
	     {
	    	 Reporter.log("chrome launched",true);
	    	 d=new ChromeDriver(options);
	     }
	     else if(browser.equals("firefox"))
	     {
	    	 Reporter.log("firefox launched",true);
	    	 d=new FirefoxDriver();
	     }
         
	     sd=d;
         d.manage().window().maximize();
         d.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
         
         //get the url
         d.get(url);
	}
	
	@BeforeMethod(groups={"smoke","regression"})
	public void beforeMethod() throws IOException
	{
		//reading from property file via utility
		String un = pobj.get_commonData("un");
		String pwd = pobj.get_commonData("pwd");
		
		//login
		Login_page pin = new Login_page(d);
		pin.getUn().sendKeys(un);
		pin.getPwd().sendKeys(pwd);
		pin.getLogin_btn().click();
		
		Reporter.log("loged in",true);
	}
	
	@AfterMethod(groups={"smoke","regression"})
	public void afterMethod()
	{
		System.out.println("loged out");
	}

	@AfterClass(groups={"smoke","regression"})
	public void afterClass()
	{
		Reporter.log("driver closed",true);
		d.quit();
	}
	
	@AfterSuite()
	public void afterSuit()
	{
		Reporter.log("DB closed",true);
	}
}
