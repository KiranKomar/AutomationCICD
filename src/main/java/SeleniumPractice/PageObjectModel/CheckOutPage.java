package SeleniumPractice.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import SeleniumPractice.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent {
	WebDriver driver;
	public CheckOutPage(WebDriver driver2) {
		super(driver2);
		this.driver=driver2;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy (xpath = "//input[@placeholder='Select Country']")
	WebElement CountyInputbox;
	
	@FindBy(xpath = "//a[@class='btnn action__submit ng-star-inserted']")
WebElement	placeorder;
	
	By options=By.xpath("//section[@class='ta-results list-group ng-star-inserted']//span");
	By placeo=By.xpath("//a[@class='btnn action__submit ng-star-inserted']");


	
	public void EnteringTheCountry(String input)
	{
		CountyInputbox.sendKeys(input);
	}
	
	public List<WebElement> listOfDropdown()
	{
		waitForelementtoappear(options);
		
		return driver.findElements(options);
	}
	
	public void dropdownClick(List <WebElement> options)
	{
		WebElement ele=options.stream().filter(opt -> opt.getText().equalsIgnoreCase("india")).findFirst()
		.orElse(null);
		ele.click();
		
	}
	public OrderCompletedPage placeOrder()
	{
		javascriptScroll();
		waitForelementtoappear(placeo);
		placeorder.click();
	
		return new OrderCompletedPage(driver) ;
	}
	
	
	

}
