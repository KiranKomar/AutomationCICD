package SeleniumPractice.PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import SeleniumPractice.AbstractComponent.AbstractComponent;

public class OrderCompletedPage extends AbstractComponent{
WebDriver driver;
	public OrderCompletedPage(WebDriver driver2) {
		super(driver2);
		this.driver=driver2;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy (css=".hero-primary")
	WebElement successmessage;
	
	
	
	public String isSuccessMessageDisplayed()
	{
		return successmessage.getText();
	}
	
	
	
	
	

}
