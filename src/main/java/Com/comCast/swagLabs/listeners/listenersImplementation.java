package Com.comCast.swagLabs.listeners;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import Com.comCast.swagLabs.baseClass.BaseClass_Implementation;

public class listenersImplementation implements ITestListener,ISuiteListener {
	
 public ExtentReports reports=new ExtentReports();
public ExtentSparkReporter spark;
public ExtentTest test;



	@Override
	public void onStart(ISuite suite) {
		
		Date date=new Date();
		String newdate = date.toString().replace(":","_").replace(" ", "_");
		spark=new ExtentSparkReporter("./AdvanceReport/"+newdate+".html");
		spark.config().setDocumentTitle("AdvanceReport SwagLabs");
		spark.config().setReportName("Swaglab report");
		spark.config().setTheme(Theme.DARK);
		reports=new ExtentReports();
		reports.attachReporter(spark);
		reports.setSystemInfo("OS", "Window");
		reports.setSystemInfo("Browser", "Chrome");
		
		Reporter.log("Report configuration",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		reports.flush();
		Reporter.log("Report Backup",true);
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testscriptname = result.getMethod().getMethodName();
		test=reports.createTest(testscriptname);
		test.log(Status.INFO, "===========>"+testscriptname+"Execution Start<===========");
		Reporter.log("====="+testscriptname+"Execution started",true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testscriptName = result.getMethod().getMethodName();
		test.log(Status.PASS, "===========>"+testscriptName+"Execution Success<===========");
		Reporter.log("======"+testscriptName+"Execution Success=====",true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testscriptName = result.getMethod().getMethodName();
		test.log(Status.FAIL,"===========>"+testscriptName+"Execution Failure<===========");
		Date date = new Date();
		String newDate = date.toString().replaceAll("","_").replaceAll(":", "_");
		Reporter.log("======"+testscriptName+"Execution Failure =====",true);
		TakesScreenshot ts=(TakesScreenshot)BaseClass_Implementation.sdriver;
		String screenshotAs = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(screenshotAs,testscriptName+newDate);
		
		/*TakesScreenshot ts=(TakesScreenshot)BaseClassImplementation.sdriver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File file = new File("./TakeScreenShot/"+testscriptName+newDate+".png");
		try {
			org.openqa.selenium.io.FileHandler.copy(src, file);
		} catch (IOException e) {
			e.printStackTrace();
		}
		*/
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testscriptName = result.getMethod().getMethodName();
		test.log(Status.SKIP,"===========>"+testscriptName+"TestScript Skipped<===========");
		Reporter.log("======"+testscriptName+"Execution Skipped =====",true);
	}
  
	
	
	
}
