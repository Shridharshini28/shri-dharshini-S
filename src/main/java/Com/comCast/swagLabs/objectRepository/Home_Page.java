package Com.comCast.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
 public WebDriver driver;

public Home_Page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
//1stScript
@FindBy(xpath="//div[text()='Sauce Labs Fleece Jacket']")private WebElement Product;

public WebDriver getDriver() {
	return driver;
}
public WebElement getProduct() {
	return Product;
}
//2Script DropDown Webelement
@FindBy(className = "product_sort_container")private WebElement Dropdownelement;
public WebElement getDropdownelement() {
	return Dropdownelement;
}
@FindBy(xpath="//div[text()='Sauce Labs Onesie']")private WebElement Product1;
public WebElement getProduct1() {
	return Product1;
}
//3rd Script
@FindBy(xpath="//div[text()='Test.allTheThings() T-Shirt (Red)']")private WebElement Product2;

public WebElement getProduct2() {
	return Product2;
}

}
