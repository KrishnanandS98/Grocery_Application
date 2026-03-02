package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@data-toggle='dropdown']")
	WebElement adminBtn;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/logout' and @class='dropdown-item']")
	WebElement logoutBtn;//
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class = 'small-box-footer']")
	WebElement moreInfoAdminUsers;
	@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")
	WebElement moreinfoManageNews;

	public HomePage clickAdminButton() {

		adminBtn.click();
		return this;

	}

	public LoginPage clickLogoutButton() {

		logoutBtn.click();
		return new LoginPage(driver);

	}

	public AdminUserPage clickAdminUsersMoreinfo() {

		moreInfoAdminUsers.click();
		return new AdminUserPage(driver);
	}

	public ManageNewsPage clickManageNewsMoreinfo() {

		moreinfoManageNews.click();
		return new ManageNewsPage(driver);
	}
}
