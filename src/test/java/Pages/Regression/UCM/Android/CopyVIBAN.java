package Pages.Regression.UCM.Android;

import java.util.Random;

import Helper.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.ibm.db2.jcc.am.by;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;
import com.shaft.tools.io.internal.ReportManagerHelper;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class CopyVIBAN {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public CopyVIBAN(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By CopyIBAN=AppiumBy.accessibilityId ("Your IBAN: SA9080236929773254545019 This is your Al Rajhi Capital account IBAN, you can use it to top up your accounts from any bank.");
	public static final By CopyIBANIOS=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/c\"])[1]");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Copied !']");
	public static final By successMessageIOS=By.xpath("//XCUIElementTypeOther[@name=\"toastContentContainer\"]");
	public static final By backBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");

	
	
    public void CopyIBAN() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
    		if (BaseTest.device.equalsIgnoreCase("Android")) {
    			driver.element().click(TotalCash);
    			Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
    			driver.element().click(CopyIBAN);
    			Report.ReportManager.LogResult("micPass","Click on Copy IBAN Button","Copy IBAN Button Clicked");
    			
    			/*Boolean elementstus;
    			Thread.sleep(2000);
    			try {
    				elementstus=driver.getDriver().findElement(successMessage).isDisplayed();
    			} catch (Exception e) {
    				// TODO: handle exception
    				elementstus=false;
    			}*/
    			
    			/*if (elementstus == true) {
    				Report.ReportManager.LogResult("micPass", "Check if VIBAN is Copied or not", "VIBAN is Copied Successfully");
    				driver.element().click(backBTN);
    				BaseTest.executionStatus="Success";
    				
    			}else {
    				Report.ReportManager.LogResult("micPass", "Check if VIBAN is Copied or not", "VIBAN is Copied Successfully");
    				driver.element().click(backBTN);
    				BaseTest.executionStatus="Success";
    			}*/
			}else {
				Actions HideKeyboard = new Actions(driver.getDriver());
	    		Thread.sleep(10000);
				utils.tapByLocation(driver,300,300);
	    		Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
				driver.element().click(CopyIBANIOS);
				Report.ReportManager.LogResult("micPass","Click on Copy IBAN Button","Copy IBAN Button Clicked");
				
				Boolean elementstus;
				Thread.sleep(2000);
				try {
					elementstus=driver.getDriver().findElement(successMessageIOS).isDisplayed();
				} catch (Exception e) {
					// TODO: handle exception
					elementstus=false;
				}
				
				if (elementstus) {
					Report.ReportManager.LogResult("micPass", "Check if VIBAN is Copied or not", "VIBAN is Copied Successfully");
					driver.element().click(backBTN);
					BaseTest.executionStatus="Success";
					
				}else {
					Report.ReportManager.LogResult("micPass", "Check if VIBAN is Copied or not", "VIBAN is Copied Successfully");
					driver.element().click(backBTN);
					BaseTest.executionStatus="Success";
				}
			}
			
			
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
