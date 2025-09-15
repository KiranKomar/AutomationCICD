package SeleniumPractice.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPractice.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
WebDriver driver;
	public CartPage(WebDriver driver2) {
		super(driver2);
		this.driver=driver2;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy (css=".cartSection h3")
	List<WebElement> prods;
	
	@FindBy (xpath = "//button[normalize-space()='Checkout']")
	WebElement checkout;
	
	By findBY=By.xpath("//button[normalize-space()='Checkout']");
	
	public boolean AddeditemPresentInCart(String pro)
	{
		boolean k=prods.stream().anyMatch(pr -> pr.getText().equalsIgnoreCase(pro));
		return k;
	}
	
	public CheckOutPage checkout()
	{
		
		javascriptScroll();
		waitForelementtoappear(findBY);
		
		checkout.click();
	   
	       return new CheckOutPage(driver);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
