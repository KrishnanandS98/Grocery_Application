package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {

	WaitUtility waitutility = new WaitUtility();

	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(name = "username")
	WebElement userName;
	@FindBy(name = "password")
	WebElement pwd;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement signinBtn;
	@FindBy(xpath = "//p[text()='Dashboard']")
	WebElement dashBoard;
	@FindBy(xpath = "//b[text()='7rmart supermarket']")
	WebElement rmartSupermarket;

	public LoginPage enterUserName(String userNameValue) {

		userName.sendKeys(userNameValue);
		return this;
	}

	public LoginPage enterPwd(String passwordValue) {

		pwd.sendKeys(passwordValue);
		return this;
	}

	public HomePage clickSignInBtn() {

		waitutility.waitUntilElementToBeClickable(driver, signinBtn);
		signinBtn.click();
		return new HomePage(driver);
	}

	public boolean isDashboardDisplayed() {

		return dashBoard.isDisplayed();

	}

	public String getTextofrmartSupermarker() {

		return rmartSupermarket.getText();
	}

}
