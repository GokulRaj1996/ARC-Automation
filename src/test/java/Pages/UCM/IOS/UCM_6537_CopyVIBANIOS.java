package Pages.UCM.IOS;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.ibm.db2.jcc.am.by;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;
import com.shaft.tools.io.internal.ReportManagerHelper;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6537_CopyVIBANIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6537_CopyVIBANIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By CopyIBAN=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/c\"])[1]");
	public static final By successMessage=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[1]");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By TotalCashIOS= By.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item' and @label='Total Cash \uE92B']");

	
	
    public void CopyVIBANIOS() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		Thread.sleep(10000);
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(CopyIBAN);
			ReportManager.LogResult("micPass","Click on Copy IBAN Button","Copy IBAN Button Clicked");
			
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if VIBAN is Copied or not", "VIBAN is Copied Successfully");						
				driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micPass", "Check if VIBAN is Copied or not", "Error in Coping IBAN");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
