package Com.comCast.swagLabs.genricUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webDriverUtility {
	public void tomaximize(WebDriver driver) {
		driver.manage().window().maximize();
		
	}
	
	public void implictwait(WebDriver driver,int time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
	
	public void toGoBack(WebDriver driver) {
		driver.navigate().back();
	}
	
	public void toGoForward(WebDriver driver) {
		driver.navigate().forward();
	}
	public void Refresh(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	public void waitForOfElement(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void elementToBeClickable(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver,String NameOrId) {
		driver.switchTo().frame(NameOrId);
	}
	public void switchToFrame(WebDriver driver, WebElement elemnt) {
		driver.switchTo().frame(elemnt);
	}
	
	public void switchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void switchToAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public String switchToAlertandGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}
	public void switchToAlertandSendKeys(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	
	//select class
	
	public void select(WebElement element,String value) {
		Select sel=new Select(element);
		sel.selectByValue(value);
	}
	
	public void select(WebElement element,int index) {
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	
	public void select(String text,WebElement element) {
		Select sel=new Select(element);
		sel.selectByVisibleText(text);
		
	}
	
	public void selectContains(String Containstext, WebElement ele) {
		Select sel=new Select(ele);
		sel.selectByContainsVisibleText(Containstext);
	}
	
	//action class
	
	public void clickOnWebElement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.click(element).perform();
	}
public void doubleclickOnWebelement(WebDriver driver,WebElement element) {
	Actions act=new Actions(driver);
	act.contextClick(element).perform();
}
public void scrollToWebelement(WebDriver driver,WebElement element) {
	Actions act=new Actions(driver);
	act.scrollToElement(element).perform();
}
public void drageAndDropWebelement(WebDriver driver,WebElement src,WebElement target) {
	Actions act=new Actions(driver);
	act.dragAndDrop(src, target).perform();
}
//switch to parent window
public void switchToParentWindow(WebDriver driver,String parentID) {
	driver.switchTo().window(parentID);
}
//switch to windows
public void switchToWindow(WebDriver driver) {
	Set<String> AllIds = driver.getWindowHandles();
	for (String id : AllIds) {
		driver.switchTo().window(id);
	}
}
public void switchToWindowByTitle(WebDriver driver,String partialTitle) {
	Set<String> AllWindows = driver.getWindowHandles();
	for (String win : AllWindows) {
		driver.switchTo().window(win);
		if(driver.getTitle().contains(partialTitle)) {
			break;
		}
		
		
	}
}
//switching to ChildWindow
public void switchToChildWindow(WebDriver driver) {
	String parentId = driver.getWindowHandle();
	Set<String> AllIds = driver.getWindowHandles();
	for (String id : AllIds) {
		if(!id.equals(parentId)) {
			driver.switchTo().window(id);
			break;
		}
	}
}
public String takeScrenshotofWebPage(WebDriver driver,String screenshortname) throws IOException {
	TakesScreenshot ts=(TakesScreenshot)driver;
	File src = ts.getScreenshotAs(OutputType.FILE);
	File des = new File("./ScreenShot/"+screenshortname+".png");
	FileHandler.copy(src, des);
	return des.getAbsolutePath();
}
}
