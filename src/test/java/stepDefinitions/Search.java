package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.SearchResutPage;

public class Search {

	WebDriver driver;
	private HomePage homePage;
	private SearchResutPage searchResultPage;
	

	@Given("User opens the application")
	public void user_opens_the_application() {

	
		driver = DriverFactory.getDriver();
	}

	@When("User enter valid product {string} into search box field")
	public void user_enter_valid_product_into_search_box_field(String validProductText) {

		homePage = new HomePage(driver);
		homePage.enterProductIntoSearchBox(validProductText);

	}

	@And("User clicks on search button")
	public void user_clicks_on_search_button() {

		searchResultPage = homePage.clickOnSearchButton();

	}

	@Then("User should get valid product display in search results")
	public void user_should_get_valid_product_display_in_search_results() {

		// searchResultPage = new SearchResutPage(driver);

		Assert.assertTrue(searchResultPage.displayStatusOfValidProduct());

	}

	@When("User enters invalid product {string} into search field")
	public void user_enters_invalid_product_into_search_field(String invalidProducts) {

		homePage = new HomePage(driver);
		homePage.enterProductIntoSearchBox(invalidProducts);
	}

	@Then("User should get a massage about the no product matching")
	public void user_should_get_a_massage_about_the_no_product_matching() {

		// searchResultPage = new SearchResutPage(driver);

		Assert.assertTrue(searchResultPage.getMassageText()
				.equalsIgnoreCase("There is no product that matches the search criteria."));

	}

	@When("User dont enter any product name into search box field")
	public void user_dont_enter_any_product_name_into_search_box_field() {

		homePage = new HomePage(driver);
	}

}
