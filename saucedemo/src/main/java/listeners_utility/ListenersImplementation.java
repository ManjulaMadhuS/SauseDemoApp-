package listeners_utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import baseClass.BaseClass;

public class ListenersImplementation implements ITestListener , ISuiteListener{

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("Test start");
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
	}

	@Override
	public void onTestFailure(ITestResult res) {
		String testName = res.getMethod().getMethodName();
		
		Date date=new Date();
		String c_date =date.toString().replace(" ","_").replace(":", "_");
		
		TakesScreenshot ts = (TakesScreenshot)BaseClass.sd;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dst= new File("./ScreenShot/"+testName+""+c_date+".png");
		try {
			FileHandler.copy(src, dst);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log("Test finsh");
	}

}
