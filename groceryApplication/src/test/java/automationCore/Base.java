package automationCore;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constants.Constant;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ScreenShotUtility;

public class Base {

	Properties prop;
	FileInputStream fileInputStrm;
	
	public WebDriver driver;
	
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	
	public void initializeBrowser(String browsers) throws IOException
	{
		
	//driver = new ChromeDriver();
		
		prop = new Properties();
		fileInputStrm = new FileInputStream(Constant.CONFIGFILE);
		prop.load(fileInputStrm);
		if(browsers.equalsIgnoreCase("Chrome")) 
			
		{
			
			driver = new ChromeDriver();
		}
		else if(browsers.equalsIgnoreCase("FireFox"))
		{
			driver = new FirefoxDriver();
			
		}
		else if(browsers.equalsIgnoreCase("Edge"))
		{
			WebDriverManager.edgedriver();
			driver=new EdgeDriver ();	
			
		}
	//driver.get("https://groceryapp.uniqassosiates.com/admin/login");
		driver.get(prop.getProperty("url"));
	driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@AfterMethod//(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException{
		if(itestresult.getStatus()==ITestResult.FAILURE) {
			ScreenShotUtility screenshotutility=new ScreenShotUtility();
			screenshotutility.getScreenshot(driver, itestresult.getName());
		}
		 // driver.close();
		//driver.quit();
	}
	
}
