package testScript;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import automationCore.Base;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base {
	HomePage homePageObj;
	ManageNewsPage manageNewsObj;

	@Test(description = "user is trying to create a new news")
	public void verifyUserAbletoAddNews() throws IOException {

		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homePageObj = loginPageGroceryApnObj.clickSignInBtn();
		// HomePage homePageObj = new HomePage(driver);
		manageNewsObj = homePageObj.clickManageNewsMoreinfo();

		// ManageNewsPage manageNewsObj = new ManageNewsPage(driver);
		manageNewsObj.clickNewBtnManageNews();

		String newsVariable = ExcelUtility.getStringData(0, 0, "ManageNews");
		manageNewsObj.enterNews(newsVariable).clickSaveBtnManageNews();

		Boolean alertPopupCloseManageNews = manageNewsObj.isAlertPopupCloseManageNews();
		Assert.assertTrue(alertPopupCloseManageNews, "user not able to save news");
	}

	@Test(description = "user is searching for the created news")
	public void verifyUserAbletoSearchAndFindNews() throws IOException {
		String userNameValue = ExcelUtility.getStringData(0, 0, "LoginSheet");
		String passwordValue = ExcelUtility.getStringData(0, 1, "LoginSheet");

		LoginPage loginPageGroceryApnObj = new LoginPage(driver);
		loginPageGroceryApnObj.enterUserName(userNameValue).enterPwd(passwordValue);

		homePageObj = loginPageGroceryApnObj.clickSignInBtn();
		// HomePage homePageObj = new HomePage(driver);
		manageNewsObj = homePageObj.clickManageNewsMoreinfo();
		// ManageNewsPage manageNewsObj = new ManageNewsPage(driver);
		manageNewsObj.clickSearchBtnManageNews();

		String searchEnterTextManageNewsV = ExcelUtility.getStringData(1, 0, "ManageNews");
		manageNewsObj.enterTextSearchManageNews(searchEnterTextManageNewsV).clickSearchBtnAfterEnterTextManageNews();

		String expected = "Indian 1";
		String actual = manageNewsObj.getTextofSearchResultNewsManageNews();
		Assert.assertEquals(actual, expected, "user not able to find the search result");
	}
}
