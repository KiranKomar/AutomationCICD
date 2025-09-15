package SeleniumPractice.PageObjectModel;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPractice.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='userEmail']")
	WebElement email;
	@FindBy(xpath = "//input[@id='userPassword']")
	WebElement password;
	@FindBy(xpath = "//input[@id='login']")
	WebElement LoginButton;
	@FindBy(css = "[class*='flyInOut']")
	WebElement errormessage;
	
	public String errorMessage()
	{
		waitForWebelementtoappear(errormessage);
		return errormessage.getText();
	}

	public void goTo()

	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	public ProductCatelog loginProcess(String em, String pass) {
		email.sendKeys(em);
		password.sendKeys(pass);
		javascriptScrolling(LoginButton);
		
		
		try {
		    waitForWebelementtoappear(LoginButton);
		    LoginButton.click();
		} catch (ElementClickInterceptedException e) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].click();", LoginButton);
		}
	
		
		  return new ProductCatelog(driver);
	}


}
