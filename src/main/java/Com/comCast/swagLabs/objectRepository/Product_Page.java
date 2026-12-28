package Com.comCast.swagLabs.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_Page {
WebDriver driver;
public Product_Page(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(id = "add-to-cart")private WebElement AddtoCard;
@FindBy(className = "shopping_cart_link")WebElement Addtocard_icon;
public WebDriver getDriver() {
	return driver;
}
public WebElement getAddtoCard() {
	return AddtoCard;
}
public WebElement getAddtocard_icon() {
	return Addtocard_icon;
}

}