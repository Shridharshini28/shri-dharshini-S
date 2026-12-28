package Maven;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Com.comCast.swagLabs.objectRepository.AddtoCardPage;
import Com.comCast.swagLabs.objectRepository.Home_Page;
import Com.comCast.swagLabs.objectRepository.Product_Page;
import Com.comCast.swagLabs.baseClass.BaseClass_Implementation;
import Com.comCast.swagLabs.genricUtility.webDriverUtility;
import Com.comCast.swagLabs.genricUtility.excelFileUtility;
public class AddtoremoveannotationsTest extends BaseClass_Implementation {
	@Test(groups="regression")
	public void addtoremoveannotationsTest() throws Throwable {
	excelFileUtility elib=new excelFileUtility();
	String DROPDOWN = elib.readDataFromExcel("VerifyProduct", 1, 2);
	webDriverUtility wlib=new webDriverUtility();
	wlib.tomaximize(driver);
	wlib.implictwait(driver, 30);
    Home_Page HP=new Home_Page(driver);
    WebElement element = HP.getDropdownelement();
	wlib.selectContains(DROPDOWN, element);
	 HP.getProduct2().click();
	 Product_Page PP=new Product_Page(driver);
	 PP.getAddtoCard().click();
	 PP.getAddtocard_icon().click();
	 
	 AddtoCardPage acp=new AddtoCardPage(driver);
	 acp.getRemoveCart().click();
    
     acp.getContinueShopping().click();
	
}
}

/*String PRODUCTNAME1 = elib.readDataFromExcel("VerifyProduct", 1, 3);
	String VALIDATION = elib.readDataFromExcel("VerifyProduct", 1, 4);
	*/