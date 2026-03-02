package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationCore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends Base {
	HomePage homepage;

	@Test(description = "user is logging out from the current session")
	public void verifyUserAbleToLogoutSuccesfully() throws IOException {

		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");
		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homepage = loginPageGroceryApnObj.clickSignInBtn();
		// HomePage homePageObj = new HomePage(driver); since we are passing driver 2
		// times we are removing this
		homepage.clickAdminButton();
		loginPageGroceryApnObj = homepage.clickLogoutButton();
		String expected = "7rmart supermarket";
		String actual = loginPageGroceryApnObj.getTextofrmartSupermarker();
		Assert.assertEquals(actual, expected, Constant.USERLOGOUT);

	}
}
