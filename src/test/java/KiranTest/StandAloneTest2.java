package KiranTest;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest2 {

	public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	String pro="IPHONE 13 PRO";
	
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	
	driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("kiranskylp1@gmail.com");
	driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Abcd@1234");
driver.findElement(By.xpath("//input[@id='login']")).click();

//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("div[class*=mb-3]")));

List<WebElement>cards=driver.findElements(By.cssSelector("div[class*=mb-3]"));
WebElement prod=cards.stream().filter(car->car.findElement(By.cssSelector("b")).getText().equals(pro)).findFirst().orElse(null);

prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();


wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Product Added To Cart']")));
//div[@class='ngx-spinner-overlay ng-tns-c31-5 ng-trigger ng-trigger-fadeIn ng-star-inserted']
//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("//div[@class='ngx-spinner-overlay ng-tns-c31-5 ng-trigger ng-trigger-fadeIn ng-star-inserted']"))));

driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();

List<WebElement> prods=driver.findElements(By.cssSelector(".cartSection h3"));
boolean ut=prods.stream().anyMatch(pr-> pr.getText().equalsIgnoreCase(pro));
System.out.println(ut);
Assert.assertTrue(ut);
// Create JavascriptExecutor reference
JavascriptExecutor js = (JavascriptExecutor) driver;

// Scroll down by one mouse wheel rotation (~120px)
js.executeScript("window.scrollBy(0, 120);");
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='Checkout']")));
driver.findElement(By.xpath("//button[normalize-space()='Checkout']")).click();


driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("ind");

List<WebElement> options =wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//section[@class='ta-results list-group ng-star-inserted']//span")));

WebElement ele=options.stream().filter(opt->opt.getText().equalsIgnoreCase("india")).findFirst().orElse(null);
ele.click();
js.executeScript("window.scrollBy(0, 120);");
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")));

driver.findElement(By.xpath("//a[@class='btnn action__submit ng-star-inserted']")).click();
Assert.assertTrue(driver.findElement(By.cssSelector(".hero-primary")).getText().equalsIgnoreCase("Thankyou for the order."));
driver.close();

	}

}
