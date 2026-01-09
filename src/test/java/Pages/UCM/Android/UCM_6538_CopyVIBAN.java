package Pages.UCM.Android;

import java.util.Random;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.ibm.db2.jcc.am.by;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;
import com.shaft.tools.io.internal.ReportManagerHelper;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class UCM_6538_CopyVIBAN {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6538_CopyVIBAN(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By CopyIBAN= AppiumBy.accessibilityId("Your IBAN: SA5280236784567254545019 This is your Al Rajhi Capital account IBAN, you can use it to top up your accounts from any bank.");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Copied !']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	
	
    public void CopyIBAN() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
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
				ReportManager.LogResult("micFail", "Check if VIBAN is Copied or not", "Error in Coping IBAN");	
				driver.element().click(backBTN);
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
