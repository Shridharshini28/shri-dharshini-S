package Com.comCast.swagLabs.baseClass;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import Com.comCast.swagLabs.objectRepository.AddtoCardPage;
import Com.comCast.swagLabs.objectRepository.LoginPage;
import Com.comCast.swagLabs.genricUtility.propertyFileUtility;
import Com.comCast.swagLabs.genricUtility.webDriverUtility;

public class BaseClass_Implementation {
	public propertyFileUtility plib=new propertyFileUtility();
	public webDriverUtility Wlib=new webDriverUtility();
	public WebDriver driver;
	public static WebDriver sdriver=null;
	
	
	@BeforeSuite(groups={"smoke","integration","regression"})
	public void beforesuite() {
		Reporter.log("DataBase connected successful",true);
	}
	
	
	@BeforeTest(groups={"smoke","integration","regression"})
	public void beforetest() {
		Reporter.log("Vpn connected successful",true);
	}
	//@Parameters("BROWSER")
	@BeforeClass(groups={"smoke","integration","regression"})
	public void beforeclass() throws Throwable {
		//public void beforeclass(String browser) throws Throwable {
		Reporter.log("Open browser",true);
		//String BROWSER=browser;
		String BROWSER	 = plib.readDataFromPropertyfile("Browser");
		 if(BROWSER.equals("Chrome")) {
		      ChromeOptions option =new ChromeOptions();
		      Map<String, Object> pref=new HashMap<>();
		      pref.put("profile.password_manager_leak_detection",false);
		          option.setExperimentalOption("prefs", pref);
		          driver=new ChromeDriver(option);
		    }
		    else if (BROWSER.equals("Edge")) {
		      driver=new EdgeDriver();
		    }
		    else if(BROWSER.equals("Safari")){
		    driver=new SafariDriver();  
		    }  
		    else {
		      driver=new FirefoxDriver();
		    }
		 sdriver=driver;
		 Wlib.tomaximize(driver);
		 Wlib.implictwait(driver, 10);
		
	}
	@BeforeMethod(groups={"smoke","integration","regression"})
	public void beforemethod() throws Throwable {
	String URL  = plib.readDataFromPropertyfile("URL");
	String USERNAME = plib.readDataFromPropertyfile("UserName");
	String PASSWORD = plib.readDataFromPropertyfile("Password");
	driver.get(URL);
 	LoginPage lp=new LoginPage(driver);
	lp.getUsernametextFild().sendKeys(USERNAME);
	lp.getPasswordtextFild().sendKeys(PASSWORD);
	Thread.sleep(2000);
    lp.getLoginbutton().click();
	}
	@AfterMethod(groups={"smoke","integration","regression"})
	public void aftermethod() {
		AddtoCardPage Acp=new AddtoCardPage(driver);
		 Acp.getBurger_Menu().click();
		 Acp.getLogOut().click();
		Reporter.log("logout successfully",true);
	}
	@AfterClass(groups={"smoke","integration","regression"})
	public void afterclass() {
		driver.quit();
		Reporter.log("Close the browser",true);
	}
	@AfterTest(groups={"smoke","integration","regression"})
	public void aftertest() {
		Reporter.log("vpn disconnected successfully",true);
	}
	@AfterSuite(groups={"smoke","integration","regression"})
	public void aftersuite() {
		Reporter.log("DataBase disconnected successfully",true);
	}
}
