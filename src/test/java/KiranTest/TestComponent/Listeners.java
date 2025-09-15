package KiranTest.TestComponent;
import org.testng.ITestListener;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import KiranTest.resources.ExtentReport;


public class Listeners extends BaseTest implements ITestListener {
	ThreadLocal<ExtentTest> tr=new ThreadLocal<>(); 
	ExtentReports rep=ExtentReport.getReportObject();
	ExtentTest test;
	@Override
	public void onTestStart(ITestResult result) {
		test=rep.createTest(result.getMethod().getMethodName());
		tr.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		tr.get().log(Status.PASS, "test is passed");
	}
	

	@Override
	public void onTestFailure(ITestResult result) {
	    tr.get().fail(result.getThrowable());
	    String path = null;  // declare only once here
try {
	driver=  (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
	
} catch (Exception e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}    try {
	        path = getScreenshot(result.getMethod().getMethodName()); // assign to existing variable
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    if (path != null) {
	        tr.get().addScreenCaptureFromPath(path, result.getMethod().getMethodName());
	    }
	}
	

	@Override
	public void onTestSkipped(ITestResult result) {}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {}

	@Override
	public void onStart(ITestContext context) {}

	@Override
	public void onFinish(ITestContext context) {
		rep.flush();
	}

}
