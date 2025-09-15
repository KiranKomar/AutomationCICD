package SeleniumPractice.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumPractice.PageObjectModel.CartPage;
import SeleniumPractice.PageObjectModel.OrdersPage;

public class AbstractComponent {
	WebDriver driver;
	
	 public AbstractComponent(WebDriver driver2) {
	this.driver=driver2;// TODO Auto-generated constructor stub
	PageFactory.initElements(driver,this);
	
	}
	 @FindBy (xpath="//button[@routerlink='/dashboard/cart']")
	 WebElement Cart;
	 
	 @FindBy (xpath="//button[@routerlink='/dashboard/myorders']")
	 WebElement myorders;
	 
	
	 public CartPage addtocart()
	 { 
		 Cart.click();
		
			return new CartPage(driver);
	 }
	 public OrdersPage OrderClick()
	 { 
		 myorders.click();
		
			return new OrdersPage(driver);
	 }
	 
	 
public void waitForelementtoappear(By findBY)
{	 
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));	
wait.until(ExpectedConditions.visibilityOfElementLocated(findBY));
	
}
public void waitForWebelementtoappear(WebElement findBY)
{	 
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));	
wait.until(ExpectedConditions.visibilityOf(findBY));
	
}
public void ClickingElement(WebDriver driver, WebElement element) {
    try {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    } catch (ElementClickInterceptedException e) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
}
public void waitForelementtodisappear(WebElement findBY)
{	 
	//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));	
//wait.until(ExpectedConditions.invisibilityOf(findBY));
	
}
public void waitForelementtodisappearwithBy(By findBY)
{	 
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));	
wait.until(ExpectedConditions.invisibilityOfElementLocated(findBY));
	
}
public void waitForElementsToAppear(By locator) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
}

	public void javascriptScroll()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 120);");
		
	}
	
	public void javascriptScrolling(WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	
	
	
	
	
	
}
