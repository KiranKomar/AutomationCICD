package KiranTest.stepdefination;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import KiranTest.TestComponent.BaseTest;
import SeleniumPractice.PageObjectModel.CartPage;
import SeleniumPractice.PageObjectModel.CheckOutPage;
import SeleniumPractice.PageObjectModel.LandingPage;
import SeleniumPractice.PageObjectModel.OrderCompletedPage;
import SeleniumPractice.PageObjectModel.ProductCatelog;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StpeDefinationImplementation extends BaseTest {
	LandingPage landingpage;
	ProductCatelog prods;
	CartPage cg;
	OrderCompletedPage orc;

	@Given("I landed on landin page")
	public void i_landed_on_landin_page() throws IOException {

		landingpage = LaunchingthePage();

	}

	@Given("^Logged in with (.+) and (.+)$")
	public void logged_in_with_Email_and_Password(String username, String password) {
	    prods = landingpage.loginProcess(username, password);  // use landingpage instead of land
	}

	@When("^i added the (.+)$")
	public void i_added_the_product_name(String pro) {
		List<WebElement> prod = prods.getProductList();
		prods.ClickOnAddtoCart(pro);


	}

	@When("^check out with (.+) and submit the order$")
	public void check_out_with_product_name_and_submit_the_order(String pro) {
		cg = prods.addtocart();

		boolean ut = cg.AddeditemPresentInCart(pro);
		Assert.assertTrue(ut);
		prods.snackbarDisappear();
		CheckOutPage cpg = cg.checkout();

		cpg.EnteringTheCountry("ind");

		List<WebElement> options = cpg.listOfDropdown();
		cpg.dropdownClick(options);

		orc = cpg.placeOrder();

	}

	@Then("{string} successmessage is displayed")
	public void successmessage_is_displayed(String st) {
		String successmessage = orc.isSuccessMessageDisplayed();
		Assert.assertTrue(successmessage.equalsIgnoreCase(st));
		driver.quit();
	}
	


}
