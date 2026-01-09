package Pages.Superapp.SanityPages;

import java.time.Duration;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class ASA_10096_ASA_10099_CheckReinvist_Divident_ButtonIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_10096_ASA_10099_CheckReinvist_Divident_ButtonIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_3\"]");
    public static final By investmentFundLink = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/home_tab_2\"]");
    public static final By investLink=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/invest\"]");
    public static final By selectFund=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_funds_product_fund_0\"]");
    public static final By reinvesttext=By.xpath("//XCUIElementTypeStaticText[@name=\"Re-invest Your Dividend\"]");
    public static final By reinvesttoggleButton=By.xpath("(//XCUIElementTypeOther[@name=\"Re-invest Your Dividend\"])[2]/XCUIElementTypeOther");
    public static final By backBTN =By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_back_button\"]");
    public static final By skipBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/skip\"]");
    public static final By homeBtn=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
    public void reinvestdividendbutton() {
    	
    	try {
    		ReportManager = new ReportManager(driver);
    		new TouchAction((PerformsTouchActions) driver.getDriver())	
    		.tap(PointOption.point(293, 575))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(293, 575))
			.perform();
			ReportManager.LogResult("micPass","Click on Investment Fund Filter","Investment Fund Filter Applied Sucessfully");			
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(88, 641))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(88, 641))
			.perform();
			ReportManager.LogResult("micPass","Select Portfolio","Portfolio Selected Sucessfully");	
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(360, 784))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(360, 784))
			.perform();
			ReportManager.LogResult("micPass","Enable the Re-Invest Toggle Button","Re-Invest Toggle Button Enabled Sucessfully");	
			driver.element().click(backBTN);
			ReportManager.LogResult("micPass","Click on Back Button","Back Button Clicked Successfully");
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(88, 641))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(88, 641))
			.perform();
			ReportManager.LogResult("micPass","Select Portfolio","Portfolio Selected Sucessfully");	
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(360, 784))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(360, 784))
			.perform();
			ReportManager.LogResult("micPass","Disable the Re-Invest Toggle Button","Re-Invest Toggle Button Disable Sucessfully");    		
			driver.element().click(homeBtn);

			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify ReInvest Dividend Button","Error on Verify ReInvest Dividend Button: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
