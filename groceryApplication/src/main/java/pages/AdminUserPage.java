package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;

public class AdminUserPage {
	
	PageUtility pageutility = new PageUtility();
	
public WebDriver driver;
	
	public AdminUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[@class='btn btn-rounded btn-danger' and @href='javascript:void(0)']") WebElement newButtonAdminUsers;
	@FindBy(id="username") WebElement userNameAdminUser;
	@FindBy(id="password") WebElement pwdAdminUser;
	@FindBy(id="user_type") WebElement userTypeDDadminUser;
	@FindBy(xpath="//button[@type='submit' and @name='Create']") WebElement saveButtonAdminUsers;
	@FindBy(xpath="//button[@type='button' and @aria-hidden='true']") WebElement alertPopupClose;
	@FindBy(xpath="//a[@class='btn btn-rounded btn-primary' and @onclick='click_button(2)']") WebElement searchAdminUser;
	@FindBy(id="un") WebElement searchUsernameAdmnUser;
	@FindBy(id="ut")WebElement userTypeDDSearchAdmnUser;
	@FindBy(xpath="//button[@class='btn btn-block-sm btn-danger' and @name='Search']") WebElement searchButtonAdminUser;
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]") WebElement searchResultUserNameAdminUser;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='btn btn-rounded btn-warning']") WebElement resetBtnAdminUser;
	@FindBy(xpath="//h1[text()='Admin Users']") WebElement assertCheckResetBtnAdminUsers;
	//h1[text()='Admin Users']
	//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='btn btn-rounded btn-warning']
	
	
	public AdminUserPage clickAdminUsersNewButton() {
		
		newButtonAdminUsers.click();
		return null;
		
	}
	
	public AdminUserPage enterUserNameAdminUser(String userNameValueAdminUser) {
		
		userNameAdminUser.sendKeys(userNameValueAdminUser);
		return this;
	}
	
	public AdminUserPage enterPwdAdminUser(String pwdValueAdminUser) {
		
		pwdAdminUser.sendKeys(pwdValueAdminUser);
		return this;
	}
	
	public AdminUserPage selectUserTypeDDAdminUser() {
		pageutility.selectDropDownWithVisibleText(userTypeDDadminUser, "Admin");
		
		//Select selUsrTypeAdmnUser = new Select(userTypeDDadminUser);
		//selUsrTypeAdmnUser.selectByVisibleText("Admin");
		return this;
		
	}
	public AdminUserPage clickSaveBtnAdmnUsers() {
		
		saveButtonAdminUsers.click();
		return this;
	}
	
	public boolean isAlertPopupClose() {
		
		
		
		return alertPopupClose.isDisplayed();
		
		
	}
	public AdminUserPage clickSearchAdminUser() {
		
		searchAdminUser.click();
		return this;
	}
    public AdminUserPage enterUserNameSearchAdminUser(String userNameSearchAdminUserV) {
		
    	searchUsernameAdmnUser.sendKeys(userNameSearchAdminUserV);
		return this;
	}
    public AdminUserPage selectUserTypeSearchAdminUser() {
    	
    	Select selUsrTypeAdmnUser = new Select(userTypeDDSearchAdmnUser);
    	selUsrTypeAdmnUser.selectByVisibleText("Admin");
		return this;
    }
    
    public AdminUserPage clickSearchButtonAdminUser() {
    	
    	searchButtonAdminUser.click();
		return this;
    }
    public String getTextofSearchResultUsernameAdmnUser() {
    	
    	return searchResultUserNameAdminUser.getText();
    }
public AdminUserPage clickResetBtnAdminUser() {
    	
	resetBtnAdminUser.click();
	return this;
    }
public boolean isAdminUsersTextDisplayedAssertCheckResetBtn() {
	
	
	
	return assertCheckResetBtnAdminUsers.isDisplayed();
	
	
}
}
