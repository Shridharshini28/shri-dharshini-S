package Maven;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Com.comCast.swagLabs.baseClass.BaseClass_Implementation;
import Com.comCast.swagLabs.genricUtility.excelFileUtility;
import Com.comCast.swagLabs.objectRepository.AddtoCardPage;
import Com.comCast.swagLabs.objectRepository.Home_Page;
import Com.comCast.swagLabs.objectRepository.Product_Page;

@Listeners(Com.comCast.swagLabs.listeners.listenersImplementation.class)
public class AddtocartannotationsTest extends BaseClass_Implementation {
@Test(groups="smoke")
public void addproductTest()throws Throwable {
	excelFileUtility elib=new excelFileUtility();
	String VALIDATION = elib.readDataFromExcel("productdetails", 1, 3); 
    Home_Page Hp=new Home_Page(driver);
    Hp.getProduct().click();
    Product_Page PP=new Product_Page(driver);
    PP.getAddtoCard().click();
    PP.getAddtocard_icon().click();
    AddtoCardPage Acp=new AddtoCardPage(driver);
    WebElement validation = Acp.getValidate_variable();  
 
 //  Assert.assertEquals(validation, VALIDATION);   
    SoftAssert ass=new SoftAssert();
   ass.assertEquals("hello", VALIDATION);
   ass.assertAll();
  
}
}
//String PRODUCTNAME = elib.readDataFromExcel("productdetails", 1, 2);
	

