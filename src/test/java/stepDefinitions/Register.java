package stepDefinitions;

import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountSuccessPage;
import pages.HomePage;
import pages.RegisterPage;
import utils.CommonUtils;

public class Register {

	WebDriver driver;
	private RegisterPage registerPage;
	private HomePage homePage;
	private AccountSuccessPage accountSuccessPage;
	private CommonUtils commonUtils;

	@Given("User navigates to Register account page")
	public void user_navigates_to_register_account_page() {

		
		driver = DriverFactory.getDriver();

		homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		registerPage = homePage.selectRegisterOption();

	}

	@When("User enters the details into below fileds")
	public void user_enters_the_details_into_below_fileds(DataTable dataTable) {

		Map<String, String> dataMap = dataTable.asMap(String.class, String.class);

		registerPage.enterFirstName(dataMap.get("firstName"));
		registerPage.enterLastName(dataMap.get("lastName"));

		commonUtils = new CommonUtils();
		registerPage.enterEmailAddress(commonUtils.getEmailWithTimeStamp());
		registerPage.enterTelephoneNumber(dataMap.get("telephone"));
		registerPage.enterPasswordField(dataMap.get("password"));
		registerPage.enterConfirmPassword(dataMap.get("password"));

	}

	@When("User enters the details into below fileds with duplicate email")
	public void User_enters_the_details_into_below_fileds_with_duplicate_email(DataTable dataTable) {

		Map<String, String> dataMap = dataTable.asMap(String.class, String.class);

		// registerPage = new RegisterPage(driver);

		registerPage.enterFirstName(dataMap.get("firstName"));
		registerPage.enterLastName(dataMap.get("lastName"));
		registerPage.enterEmailAddress(dataMap.get("email"));
		registerPage.enterTelephoneNumber(dataMap.get("telephone"));
		registerPage.enterPasswordField(dataMap.get("password"));
		registerPage.enterConfirmPassword(dataMap.get("password"));
	}

	@And("User selects privacy policy")
	public void user_selects_privacy_policy() {

		registerPage.selectPrivacyPolicy();

	}

	@And("User click on continue button")
	public void user_click_on_continue_button() throws InterruptedException {

		accountSuccessPage = registerPage.clickOnContinueButton();

		Thread.sleep(3000);

	}

	@Then("User accound should get created successfully")
	public void User_accound_should_get_created_successfully() {

		// AccountSuccessPage accountSuccessPage = new AccountSuccessPage(driver);

		Assert.assertTrue(accountSuccessPage.getPageHeading().contains("Your Account Has Been Created!"));
		
	
	}

	@And("User selects yes for news latters")
	public void user_selects_yes_for_news_latters() {

		registerPage.selectYesNewsLetter();

	}

	@Then("User should get a proper warning about duplicate email")
	public void user_should_get_a_proper_warning_about_duplicate_email() {

		Assert.assertTrue(
				registerPage.getWarningMassageText().contains("Warning: E-Mail Address is already registered!"));

	}

	@When("User dont enter any details into filed")
	public void user_dont_enter_any_details_into_filed() {

		registerPage = new RegisterPage(driver);

	}

	@Then("should get warrning massages for every mandatory field")
	public void should_get_warrning_massages_for_every_mandatory_field() {

		Assert.assertTrue(
				registerPage.getWarningMassageText().contains("Warning: You must agree to the Privacy Policy!"));

		Assert.assertEquals("First Name must be between 1 and 32 characters!",
				registerPage.getFirstnameWarningMassage());

		Assert.assertEquals("Last Name must be between 1 and 32 characters!", registerPage.getLastnameWarningMassage());

		Assert.assertEquals("E-Mail Address does not appear to be valid!", registerPage.getEmailWarningMassage());

		Assert.assertEquals("Telephone must be between 3 and 32 characters!", registerPage.getTelephoneWarning());

		Assert.assertEquals("Password must be between 4 and 20 characters!", registerPage.getPasswordWarningMassage());
	}

}
