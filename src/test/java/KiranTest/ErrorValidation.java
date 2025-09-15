package KiranTest;
import KiranTest.TestComponent.Retry;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import KiranTest.TestComponent.BaseTest;
import KiranTest.resources.ExtentReport;
import SeleniumPractice.PageObjectModel.CartPage;
import SeleniumPractice.PageObjectModel.ProductCatelog;

public class ErrorValidation extends BaseTest {
	

	@Test(groups = {"errorhandeling"}, retryAnalyzer = Retry.class)
	public void loginerrorvalidation() throws IOException
	{
	
		String pro = "IPHONE 13 PRO";
		land.loginProcess("kiranskylp1@gail.com", "Abcd@1234");

Assert.assertEquals(land.errorMessage(), "Incorrect email or password.");
	



	}
	@Test
	public void cartaddederrorvalidation()
	{
	String pro = "IPHONE 13 PRO";
	ProductCatelog prods = land.loginProcess("kiranskylp2@gmail.com", "Abcd@1234");

	List<WebElement> prod = prods.getProductList();
	prods.ClickOnAddtoCart(pro);
	CartPage cg = prods.addtocart();
    boolean ut = cg.AddeditemPresentInCart("IPPROHON 13 ");
	Assert.assertFalse(ut);
	}
}
