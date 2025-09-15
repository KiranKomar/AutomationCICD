package KiranTest.resources;

import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport {
 

public static ExtentReports getReportObject()
{
	String Path=System.getProperty("user.dir")+"\\reports\\index.html";
	ExtentSparkReporter spark=new ExtentSparkReporter(Path);
	
	spark.config().setReportName("web automation results");
	spark.config().setDocumentTitle("title getting");
	spark.config().setTheme(Theme.DARK);
	ExtentReports rep=new ExtentReports();
	rep.attachReporter(spark);
	rep.setSystemInfo("tester", "kiran");
	rep.setSystemInfo("is he a good tester", "he is fabulous tester");
	rep.createTest("initialDemo");
	return rep;

	}
	
	
}
