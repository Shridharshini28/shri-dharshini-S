package Com.comCast.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
WebDriver driver;
public LoginPage(WebDriver driver) {
this.driver=driver;
PageFactory.initElements(driver,this);
}
public WebDriver getDriver() {
	return driver;
}
public WebElement getUsernametextFild() {
	return usernametextFild;
}
public WebElement getPasswordtextFild() {
	return passwordtextFild;
}
public WebElement getLoginbutton() {
	return Loginbutton;
}
@FindBy(id = "user-name")private WebElement usernametextFild;
@FindBy(id="password")private WebElement passwordtextFild;
@FindBy(id="login-button")private WebElement Loginbutton;


//script3 validation
@FindBy(xpath="//span[text()='Products']")private WebElement validation;
public WebElement getvalidation() {
	return validation;
}



}
