package SeleniumPractice.PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPractice.AbstractComponent.AbstractComponent;

public class ProductCatelog extends AbstractComponent{
WebDriver driver;
	public ProductCatelog(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}	
	@FindBy (css =".mb-3")
	List<WebElement>cards;
	
	@FindBy (css = ".ng-animating")
	WebElement loader;
	
	
	By product=By.cssSelector(".mb-3");
	By AddtoCart=By.cssSelector(".card-body button:last-of-type");
	By Snackbar=By.xpath("//div[@aria-label='Product Added To Cart']");
	
	public List<WebElement> getProductList()
	{
		waitForelementtoappear(product);
		return cards;
	}
	public WebElement GettingProductname1(String pro)
	{
	WebElement product = getProductList().stream().filter(car -> car.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(pro))
			.findFirst().orElse(null);
	return product;

	}
	
	public void ClickOnAddtoCart(String pro)
	{
		WebElement product=GettingProductname1(pro);
	product.findElement(AddtoCart).click();
	waitForelementtoappear(Snackbar);
	waitForelementtodisappear(loader);
	
	
	}
	public void snackbarDisappear()
	{
		waitForelementtodisappearwithBy(Snackbar)	;
	}
}
