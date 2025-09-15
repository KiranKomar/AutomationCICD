package ErrorStepDef;

import java.io.IOException;

import org.testng.Assert;

import KiranTest.TestComponent.BaseTest;
import SeleniumPractice.PageObjectModel.CartPage;
import SeleniumPractice.PageObjectModel.LandingPage;
import SeleniumPractice.PageObjectModel.OrderCompletedPage;
import SeleniumPractice.PageObjectModel.ProductCatelog;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ErrorStep extends BaseTest {
	LandingPage landingpage;
	ProductCatelog prods;
	CartPage cg;
	OrderCompletedPage orc;
	
	
	@Given("Landed on ecomerce page")
	public void Landed_on_ecomerce_page() throws IOException   {

		landingpage = LaunchingthePage();
		

	}
	@When("^Logged in with (.+) and (.+)$")
	public void logged_in_with_Email_and_Password(String username, String password) {
	    prods = landingpage.loginProcess(username, password);  // use landingpage instead of land
	}
	
	@Then("{string} message is displayed")
	public void successmessage_is_displayed(String st) {
		Assert.assertEquals(land.errorMessage(), "Incorrect email or password.");
		driver.quit();
	}


}
