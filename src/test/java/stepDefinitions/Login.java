package stepDefinitions;

import java.util.Date;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.CommonUtils;

public class Login {

	WebDriver driver;
	private HomePage homePage;
	private LoginPage loginPage;
	private AccountPage accountPage;
	private CommonUtils commonUtils;

	@Given("User navigates to login page")
	public void user_navigates_to_login_page() {

		driver = DriverFactory.getDriver();

		homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		loginPage = homePage.selectLoginOption();

	}

	@When("^User enteres valid email address (.+) into email field$")
	public void user_enteres_valid_email_address_into_email_field(String emailText) {

		loginPage.enterEmailAddress(emailText);
	}

	@And("^User enters password (.+) into password filed$")
	public void user_enters_password_into_password_filed(String passwordText) {

		loginPage.enterPasswordField(passwordText);

	}

	@And("User clicks on login button")
	public void user_click_on_login_button() {

		accountPage = loginPage.clickOnLoginButton();
	}

	@Then("User should get successfuly logged in")
	public void User_should_get_successfuly_logged_in() {

		// accountPage = new AccountPage(driver);

		Assert.assertTrue(accountPage.displayStatusOfEditYourAccountInformationOption());
	}

	@When("User enteres invalid email into email field")
	public void User_enteres_invalid_email_into_email_field() {

		// loginPage = new LoginPage(driver);
		commonUtils = new CommonUtils();
		loginPage.enterEmailAddress(commonUtils.getEmailWithTimeStamp());

	}

	@When("User enteres invalid password {string} into password filed")
	public void user_enteres_invalid_password_into_password_filed(String invalidPasswordText) {

		loginPage.enterPasswordField(invalidPasswordText);

	}

	@Then("User should get proper warning massage about credentials mismatch")
	public void User_should_get_proper_warning_massage_about_credentials_mismatch() {

		String actualText=loginPage.getWarningMassageText();
		System.out.println("actual Text is : "+actualText);
		
		Assert.assertTrue(
				loginPage.getWarningMassageText().contains("Warning: No match for E-Mail Address and/or Password."));
	}

	@When("User dont enter email address into email field")
	public void user_dont_enter_email_address_into_email_field() {

		loginPage = new LoginPage(driver);
		loginPage.enterEmailAddress("");

	}

	@When("User dont enter password into password field")
	public void user_dont_enter_password_into_password_field() {

		loginPage.enterPasswordField(" ");

	}

}
