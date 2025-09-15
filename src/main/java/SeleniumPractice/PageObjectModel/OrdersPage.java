package SeleniumPractice.PageObjectModel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPractice.AbstractComponent.AbstractComponent;

public class OrdersPage extends AbstractComponent{
	WebDriver driver;
	public OrdersPage(WebDriver driver2) {
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
	}
	
	@FindBy (xpath="//table[@class='table table-bordered table-hover ng-star-inserted']//tbody//tr/td[2]")
	List<WebElement> Products;
	
	
	public boolean isorderPresent(String prod)
	{
		boolean s=false;
		for (WebElement product : Products) {
		    String actualName = product.getText().trim();
		 
		    if (actualName.equalsIgnoreCase(prod)) 
		    	{
		    		s=true;
		    		break;
		    	}
		}
		return s;
		
	}
	}
	



	
	
	
	
	
	
	


