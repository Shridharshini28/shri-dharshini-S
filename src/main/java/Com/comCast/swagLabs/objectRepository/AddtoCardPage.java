package Com.comCast.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtoCardPage {
WebDriver driver;
public AddtoCardPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath = "//div[text()='Sauce Labs Fleece Jacket']")private WebElement validate_variable;
@FindBy(id = "react-burger-menu-btn")private WebElement Burger_Menu;
@FindBy(id="logout_sidebar_link")private WebElement LogOut;
public WebDriver getDriver() {
	return driver;
}
public WebElement getValidate_variable() {
	return validate_variable;
}
public WebElement getBurger_Menu() {
	return Burger_Menu;
}
public WebElement getLogOut() {
	return LogOut;
}
//script2 verification
@FindBy(className = "inventory_item_name")private WebElement Validation;
public WebElement getValidation() {
	return Validation;
}
//script3 remove cart
@FindBy(id="remove-test.allthethings()-t-shirt-(red)")private WebElement RemoveCart;
public WebElement getRemoveCart() {
	return RemoveCart;
}
@FindBy(id = "continue-shopping")private WebElement ContinueShopping;
public WebElement getContinueShopping() {
	return ContinueShopping;
}

}
