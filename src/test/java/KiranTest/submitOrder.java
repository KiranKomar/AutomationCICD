package KiranTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import KiranTest.TestComponent.BaseTest;
import SeleniumPractice.PageObjectModel.CartPage;
import SeleniumPractice.PageObjectModel.CheckOutPage;
import SeleniumPractice.PageObjectModel.LandingPage;
import SeleniumPractice.PageObjectModel.OrderCompletedPage;
import SeleniumPractice.PageObjectModel.OrdersPage;
import SeleniumPractice.PageObjectModel.ProductCatelog;

public class submitOrder extends BaseTest {

	@Test(dataProvider = "dataprov", groups = "submittingOrder")
	public void submitOrder(HashMap<String, String> ma) throws InterruptedException {

		ProductCatelog prods = land.loginProcess(ma.get("email"), ma.get("password"));

		List<WebElement> prod = prods.getProductList();
		Thread.sleep(3000);
		prods.ClickOnAddtoCart(ma.get("pro"));

		CartPage cg = prods.addtocart();

		boolean ut = cg.AddeditemPresentInCart(ma.get("pro"));
		Assert.assertTrue(ut);
		prods.snackbarDisappear();
		CheckOutPage cpg = cg.checkout();

		cpg.EnteringTheCountry("ind");

		List<WebElement> options = cpg.listOfDropdown();
		cpg.dropdownClick(options);

		OrderCompletedPage orc = cpg.placeOrder();
		String successmessage = orc.isSuccessMessageDisplayed();
		Assert.assertTrue(successmessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void AddedOrderPresent() throws InterruptedException {
		String pro = "IPHONE 13 PRO";
		ProductCatelog prods = land.loginProcess("kiranskylp1@gmail.com", "Abcd@1234");
		OrdersPage orders = prods.OrderClick();
		Thread.sleep(3000);
		Assert.assertTrue(orders.isorderPresent(pro));
	}

	@DataProvider
	public Object[][] dataprov() throws IOException {

		List<HashMap<String, String>> data = jsonDatatoMap(
				System.getProperty("user.dir") + "/src/test/java/KiranTest/Data/PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

}
