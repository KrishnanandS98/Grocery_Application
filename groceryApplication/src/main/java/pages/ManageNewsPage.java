package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {

	public WebDriver driver;

	public ManageNewsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger' and @onclick='click_button(1)']")
	WebElement newBtnManageNews;
	@FindBy(id = "news")
	WebElement enterNewsManageNews;
	@FindBy(xpath = "//button[@type='submit' and @name='create']")
	WebElement saveBtnManageNews;
	@FindBy(xpath = "//button[@type='button' and @data-dismiss='alert']")
	WebElement alertPopupCloseManageNews;
	@FindBy(xpath = "//a[@onclick='click_button(2)' and @href='javascript:void(0)']")
	WebElement searchBtnManageNews;
	@FindBy(xpath = "//input[@class='form-control' and @placeholder='Title']")
	WebElement searchEnterTextManageNews;
	@FindBy(xpath = "//button[@name='Search' and @value='sr']")
	WebElement searchBtnAfterEnterTexttManageNews;
	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")
	WebElement searchResultNewsManageNews;

	public ManageNewsPage clickNewBtnManageNews() {

		newBtnManageNews.click();
		return this;
	}

	public ManageNewsPage enterNews(String newsVariable) {

		enterNewsManageNews.sendKeys(newsVariable);
		return this;
	}

	public ManageNewsPage clickSaveBtnManageNews() {

		saveBtnManageNews.click();
		return this;
	}

	public boolean isAlertPopupCloseManageNews() {

		return alertPopupCloseManageNews.isDisplayed();

	}

	public ManageNewsPage clickSearchBtnManageNews() {

		searchBtnManageNews.click();
		return this;
	}

	public ManageNewsPage enterTextSearchManageNews(String searchEnterTextManageNewsV) {

		searchEnterTextManageNews.sendKeys(searchEnterTextManageNewsV);
		return this;
	}

	public ManageNewsPage clickSearchBtnAfterEnterTextManageNews() {

		searchBtnAfterEnterTexttManageNews.click();
		return this;
	}

	public String getTextofSearchResultNewsManageNews() {

		return searchResultNewsManageNews.getText();
	}

}
