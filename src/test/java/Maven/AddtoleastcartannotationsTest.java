package Maven;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Com.comCast.swagLabs.objectRepository.AddtoCardPage;
import Com.comCast.swagLabs.objectRepository.Home_Page;
import Com.comCast.swagLabs.objectRepository.Product_Page;
import Com.comCast.swagLabs.baseClass.BaseClass_Implementation;
import Com.comCast.swagLabs.genricUtility.webDriverUtility;
import Com.comCast.swagLabs.genricUtility.excelFileUtility;

@Listeners(Com.comCast.swagLabs.listeners.listenersImplementation.class)
public class AddtoleastcartannotationsTest extends BaseClass_Implementation {
	@Test(groups="smoke")
	public void AddleasttocartannotationsTest()throws Throwable {	
	excelFileUtility elib=new excelFileUtility();
	String DropDown = elib.readDataFromExcel("lowPrice", 1, 2);
	String VALIDATION = elib.readDataFromExcel("lowPrice", 1, 3);
	System.out.println(DropDown);
	webDriverUtility wlib=new webDriverUtility();
	Home_Page HP=new Home_Page(driver);
	WebElement element = HP.getDropdownelement();	
	wlib.selectContains(DropDown, element);
	
	HP.getProduct1().click();
	
	Product_Page pp=new Product_Page(driver);
	pp.getAddtoCard().click();
	pp.getAddtocard_icon().click();
	AddtoCardPage Atc=new AddtoCardPage(driver);
	
	String validation = Atc.getValidation().getText();
	//Assert.assertEquals(validation, VALIDATION);
	SoftAssert ass = new SoftAssert();
	ass.assertEquals(validation, VALIDATION);
	ass.assertAll();
	}


}