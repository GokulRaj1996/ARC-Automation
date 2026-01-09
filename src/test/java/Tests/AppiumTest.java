package Tests;

import org.testng.annotations.BeforeMethod;

import com.shaft.driver.SHAFT;

import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import io.appium.java_client.remote.AutomationName;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterMethod;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class AppiumTest {
	public SHAFT.GUI.WebDriver driver;
	public static String reportName;
	public static int slNo = 0;
	public static String Screenshotstatus;
	public static int iPassCount = 0;
	public static int iFailCount = 0;
	static Calendar calander = Calendar.getInstance();
	static SimpleDateFormat formater = new SimpleDateFormat("dd-MM-YY HH:MM:ss");
	public static String iStartTime = formater.format(calander.getTime());
	SuperAppLogin superapplogin;

	@BeforeMethod(alwaysRun = true)
	// @BeforeSuite(alwaysRun=true)
	public void setUp() throws Exception {
		SHAFT.Properties.platform.set().targetPlatform(Platform.ANDROID.name());
		SHAFT.Properties.mobile.set().automationName(AutomationName.ANDROID_UIAUTOMATOR2);
		SHAFT.Properties.platform.set().executionAddress("browserstack");
		//SHAFT.Properties.browserStack.set().appUrl("bs://851c164e792cf041e8212607e0f8ca9788a66595");
		SHAFT.Properties.browserStack.set().appUrl("bs://c9972726c25689032bb77051cd563cc1a7fd6e28");
		SHAFT.Properties.browserStack.set().accessKey("eGsUdWyG5fsDhAzTrE5S");
		SHAFT.Properties.browserStack.set().username("adhirajsingh_FvA3Cs");
		SHAFT.Properties.browserStack.set().deviceName("Samsung Galaxy S22 Ultra");
		SHAFT.Properties.browserStack.set().platformVersion("12.0");
		SHAFT.Properties.browserStack.set().appName("app-release-protected.apk");
		//SHAFT.Properties.browserStack.set().appName("alrajhicapital_5_65_607.apk");
		SHAFT.Properties.browserStack.set().local(false);
		// SHAFT.Properties.browserStack.set()
		SHAFT.Properties.browserStack.set().debug(true);
		driver = new SHAFT.GUI.WebDriver();
		superapplogin = new SuperAppLogin(driver);
		try {
			ReportManager.CreateResultFile("superAppLogin","");
//			superapplogin.appLogin();
			ReportManager.TestCaseExecutiveSummary();
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Login to App", "Error on Login: /n" + e.getMessage());
			e.printStackTrace();

		}
	}

	public static String captureScreenShotMobAndriod(SHAFT.GUI.WebDriver driver, String screenshotName) {
		try {
			Thread.sleep(1500);
			String imagesDirectory = System.getProperty("user.dir") + "/screenShots" + "/";
			Calendar calander = Calendar.getInstance();
			SimpleDateFormat formater = new SimpleDateFormat("dd_MM_yy_hh_mm_ss");
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String dest = imagesDirectory + screenshotName + "-" + formater.format(calander.getTime()) + ".png";
			File destination = new File(dest);
			FileUtils.copyFile(src, destination);
			System.out.println(dest);
			return dest;
		}

		catch (Exception e) {

			return e.toString();
		}
	}

	@AfterMethod(alwaysRun = true)
	public void afterMethod() {
		driver.quit();
	}
}
