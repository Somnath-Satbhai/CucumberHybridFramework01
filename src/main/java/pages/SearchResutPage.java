package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class SearchResutPage {

	WebDriver driver;
	private ElementUtils elementUtils;

	public SearchResutPage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}

	@FindBy(linkText = "HP LP3065")
	private WebElement validHPProduct;

	@FindBy(xpath = "//input[@id='button-search']/following-sibling::p")
	private WebElement massageText;

	public boolean displayStatusOfValidProduct() {

		// return validHPProduct.isDisplayed();
		return elementUtils.displayStatusOfElement(validHPProduct, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public String getMassageText() {

		// return massageText.getText();
		return elementUtils.getTextFromElement(massageText, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}
}
