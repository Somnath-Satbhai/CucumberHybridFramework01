package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonUtils;
import utils.ElementUtils;

public class RegisterPage {

	WebDriver driver;
	private ElementUtils elementUtils;

	public RegisterPage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);
		elementUtils = new ElementUtils(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	private WebElement firstNameField;

	@FindBy(xpath = "//input[@id='input-lastname']")
	private WebElement lastNameField;

	@FindBy(xpath = "//input[@id='input-email']")
	private WebElement emailField;

	@FindBy(xpath = "//input[@id='input-telephone']")
	private WebElement telephoneField;

	@FindBy(xpath = "//input[@id='input-password']")
	private WebElement passwordField;

	@FindBy(xpath = "//input[@id='input-confirm']")
	private WebElement confirmPasswordField;

	@FindBy(xpath = "//input[@name='agree']")
	private WebElement privacyPolicyOption;

	@FindBy(xpath = "//input[@value='Continue']")
	private WebElement continueButton;

	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	private WebElement yesNewsLetterOption;

	@FindBy(xpath = "//div[contains(@class,'alert-dismissible')]")
	private WebElement warningMassage;

	@FindBy(xpath = "//input[@id='input-firstname']//following-sibling::div")
	private WebElement firstnameWarning;

	@FindBy(xpath = "//input[@id='input-lastname']//following-sibling::div")
	private WebElement lastnameWarning;

	@FindBy(xpath = "//input[@id='input-email']//following-sibling::div")
	private WebElement emailWarning;

	@FindBy(xpath = "//input[@id='input-telephone']//following-sibling::div")
	private WebElement telephoneWarning;

	@FindBy(xpath = "//input[@id='input-password']//following-sibling::div")
	private WebElement passwordWarning;

	public void enterFirstName(String firstName) {

		// firstNameField.sendKeys(firstName);
		elementUtils.typeTextIntoElement(firstNameField, firstName, 30);

	}

	public void enterLastName(String lastName) {

		// lastNameField.sendKeys(lastName);
		elementUtils.typeTextIntoElement(lastNameField, lastName, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public void enterEmailAddress(String email) {
		// emailField.sendKeys(email);
		elementUtils.typeTextIntoElement(emailField, email, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public void enterTelephoneNumber(String telephone) {

		// telephoneField.sendKeys(telephone);
		elementUtils.typeTextIntoElement(telephoneField, telephone, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public void enterPasswordField(String password) {

		// passwordField.sendKeys(password);
		elementUtils.typeTextIntoElement(passwordField, password, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public void enterConfirmPassword(String password) {

		// confirmPasswordField.sendKeys(password);
		elementUtils.typeTextIntoElement(confirmPasswordField, password, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);

	}

	public void selectPrivacyPolicy() {

		// privacyPolicyOption.click();
		elementUtils.clickOnElement(privacyPolicyOption, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public AccountSuccessPage clickOnContinueButton() {

		// continueButton.click();
		elementUtils.clickOnElement(continueButton, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);

		return new AccountSuccessPage(driver);

	}

	public void selectYesNewsLetter() {

		// yesNewsLetterOption.click();
		elementUtils.clickOnElement(yesNewsLetterOption, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public String getWarningMassageText() {

		// return warningMassage.getText();

		return elementUtils.getTextFromElement(warningMassage, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);

	}

	public String getFirstnameWarningMassage() {

		// return firstnameWarning.getText();
		return elementUtils.getTextFromElement(firstnameWarning, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public String getLastnameWarningMassage() {

		// return lastnameWarning.getText();
		return elementUtils.getTextFromElement(lastnameWarning, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);

	}

	public String getEmailWarningMassage() {

		// return emailWarning.getText();
		return elementUtils.getTextFromElement(emailWarning, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public String getTelephoneWarning() {

		// return telephoneWarning.getText();
		return elementUtils.getTextFromElement(telephoneWarning, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

	public String getPasswordWarningMassage() {

		// return passwordWarning.getText();
		return elementUtils.getTextFromElement(passwordWarning, CommonUtils.EXPLICIT_WAIT_BASIC_TIME);
	}

}
