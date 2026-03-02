package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationCore.Base;
import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {

	HomePage homepage;// reference variable

	@Test(priority = 1, description = "user is trying to login with valid credentials", groups = { "smoke" })

	public void verifyUserLoginWithValidCredentials() throws IOException {

		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");
		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homepage = loginPageGroceryApnObj.clickSignInBtn();
		Boolean dashboard = loginPageGroceryApnObj.isDashboardDisplayed();
		// Assert.assertTrue(dashboard, "user is able to login with invalid
		// credentials");
		Assert.assertTrue(dashboard, Constant.VALIDCREDENTIALERROR);
	}

	@Test(priority = 2, description = "user is trying to login with invalid credentials", retryAnalyzer = retry.Retry.class)
	public void verifyUserLoginWithInValidUseridAndValidPwd() throws IOException {

		String userNameValue = ExcelUtility.getStringData(1, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(1, 1, "LoginSheet");
		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue).clickSignInBtn();
		String expected = "7rmart supermarket";
		String actual = loginPageGroceryApnObj.getTextofrmartSupermarker();
		// Assert.assertEquals(actual, expected, "user able to login with invalid
		// credentials");
		Assert.assertEquals(actual, expected, Constant.INVALIDUSERNAMEVALIDPWD);

	}

	@Test(priority = 3, description = "user is trying to login with invalid credentials")
	public void verifyUserLoginWithValidUseridAndInValidPwd() throws IOException {

		String userNameValue = ExcelUtility.getStringData(2, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(2, 1, "LoginSheet");
		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue).clickSignInBtn();
		String expected = "7rmart supermarket";
		String actual = loginPageGroceryApnObj.getTextofrmartSupermarker();
		// Assert.assertEquals(actual, expected, "user able to login with invalid
		// credentials");
		Assert.assertEquals(actual, expected, Constant.VALIDUSERNAMEINVALIDPWD);
	}

	@Test(priority = 4, description = "user is trying to login with invalid credentials", groups = {
			"smoke" }, dataProvider = "loginProvider")
	public void verifyUserLoginWithInValidUserAndValidPwd(String userNameValue, String passwordValue)
			throws IOException {

		// String userNameValue = ExcelUtility.getStringData(3, 0, "LoginSheet");
		// String passwordValue = ExcelUtility.getStringData(3, 1, "LoginSheet");
		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue).clickSignInBtn();
		String expected = "7rmart supermarket";
		String actual = loginPageGroceryApnObj.getTextofrmartSupermarker();
		// Assert.assertEquals(actual, expected, "user able to login with invalid
		// credentials");
		Assert.assertEquals(actual, expected, Constant.INVALIDUSERNAMEINVALIDPWD);
	}

	@DataProvider(name = "loginProvider")
	public Object[][] getDataFromDataProvider() throws IOException {

		return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
// new Object[] {ExcelUtility.getStringData(3,
// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
		};
	}
}
