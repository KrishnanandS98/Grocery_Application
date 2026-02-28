package testScript;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import automationCore.Base;
import constants.Constant;
import pages.AdminUserPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;

public class AdminUserTest extends Base {
	HomePage homePageObj;
	AdminUserPage adminuserObj;

	@Test(description = "user is trying to create a new user")
	public void verifyUserAbleToCreateNewUser() throws IOException {

		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homePageObj = loginPageGroceryApnObj.clickSignInBtn();

		RandomDataUtility randomDataUtilityObj = new RandomDataUtility();
		// HomePage homePageObj = new HomePage(driver);
		adminuserObj = homePageObj.clickAdminUsersMoreinfo();

		// AdminUserPage adminuserObj = new AdminUserPage(driver);
		adminuserObj.clickAdminUsersNewButton();

		String userNameValueAdminUser = randomDataUtilityObj.randomUserName(); // ExcelUtility.getStringData(0, 0,
																				// "AdminUsers");
		String pwdValueAdminUser = randomDataUtilityObj.randomPwd(); // ExcelUtility.getStringData(0, 1, "AdminUsers");
		adminuserObj.enterUserNameAdminUser(userNameValueAdminUser).enterPwdAdminUser(pwdValueAdminUser)
				.selectUserTypeDDAdminUser().clickSaveBtnAdmnUsers();

		Boolean alertPopupClose = adminuserObj.isAlertPopupClose();
		Assert.assertTrue(alertPopupClose, Constant.ADMINUSERNEWUSER);

	}

	@Test(description = "user is searching the created user")
	public void verifyUserAbleToFindTheCreatedUserViaSearch() throws IOException {

		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homePageObj = loginPageGroceryApnObj.clickSignInBtn();
		// HomePage homePageObj = new HomePage(driver);
		adminuserObj = homePageObj.clickAdminUsersMoreinfo();

		// AdminUserPage adminuserObj = new AdminUserPage(driver);
		adminuserObj.clickSearchAdminUser();
		String selUsrTypeAdmnUser = ExcelUtility.getStringData(1, 0, "AdminUsers");
		adminuserObj.enterUserNameSearchAdminUser(selUsrTypeAdmnUser).selectUserTypeSearchAdminUser()
				.clickSearchButtonAdminUser();

		String expected = "Ramanujan";
		String actual = adminuserObj.getTextofSearchResultUsernameAdmnUser();
		Assert.assertEquals(actual, expected, Constant.ADMINUSERSEARCH);

	}

	@Test
	public void verifyUserAbleToDoReset() throws IOException {
		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homePageObj = loginPageGroceryApnObj.clickSignInBtn();
		// HomePage homePageObj = new HomePage(driver);
		adminuserObj = homePageObj.clickAdminUsersMoreinfo();

		// AdminUserPage adminuserObj = new AdminUserPage(driver);
		adminuserObj.clickResetBtnAdminUser();

		Boolean assertCheckResetBtnAdminUsers = adminuserObj.isAdminUsersTextDisplayedAssertCheckResetBtn();
		Assert.assertTrue(assertCheckResetBtnAdminUsers, Constant.ADMINUSERRESET);
	}
}
