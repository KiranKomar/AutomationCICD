package KiranTest.TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import SeleniumPractice.PageObjectModel.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;
	public LandingPage land;// here this made public because child class access it

	public WebDriver initializeDriver() throws IOException {
		Properties prop = new Properties();
		FileInputStream fs = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\java\\KiranTest\\resources\\GlobalData.properties");
		prop.load(fs);

		String browsername = System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
		if (browsername.contains("chrome")) {   // ✅ works for both chrome and chromeheadless
		    WebDriverManager.chromedriver().setup();  // make sure dependency is added in pom.xml
		    ChromeOptions options = new ChromeOptions();

		    if (browsername.contains("headless")) {   // ✅ enable headless only if passed
		        options.addArguments("--headless=new");
		        options.addArguments("--window-size=1920,1080");
		        options.addArguments("--disable-gpu");       // avoid rendering bugs
		        options.addArguments("--no-sandbox");  
		    }

		    driver = new ChromeDriver(options);
		} else if (browsername.equalsIgnoreCase("firefox")) {
driver=new FirefoxDriver();
		} else if (browsername.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;

	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage LaunchingthePage() throws IOException {
		driver = initializeDriver();
		land = new LandingPage(driver);
		land.goTo();
		return land;

	}

	@AfterMethod(alwaysRun = true)
	public void teardown() {
		driver.close();
	}


		public List<HashMap<String, String>> jsonDatatoMap(String path) throws IOException
		{		
			String jsonData = FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);
			ObjectMapper map=new ObjectMapper();		
		List<HashMap<String,String>> data=	map.readValue(jsonData, new TypeReference<List <HashMap< String,String>>>(){});
				return data;		
		}
		public String getScreenshot(String tescase) throws IOException
		{
			TakesScreenshot ts=(TakesScreenshot)driver;
	File Source=	ts.getScreenshotAs(OutputType.FILE);
			
	File file=new File(System.getProperty("user.dir")+"//reports//"+tescase+".png");

	FileUtils.copyFile(Source, file);

	return System.getProperty("user.dir")+"//reports//"+tescase+".png";


			
		}

}
