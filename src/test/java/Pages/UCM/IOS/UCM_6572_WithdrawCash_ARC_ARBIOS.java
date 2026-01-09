package Pages.UCM.IOS;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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

public class UCM_6572_WithdrawCash_ARC_ARBIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6572_WithdrawCash_ARC_ARBIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By withDrawBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");
	public static final By selectARC=AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
	public static final By withDrawAmount=By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/ucm_amount_input\"]");
	public static final By selectBenf=AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_beneficiary_account");
	//public static final By selectBenfARB=AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_1");
	public static final By selectBenfARB=AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_0");
	public static final By withDrawCashBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/withdraw_cash_ucm");
	public static final By confirmBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[6]");	
	 public static final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
	public static final By Done = AppiumBy.accessibilityId("Done");
	public static final By withDrawCashBTNIOS=AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/button_1\"]");



	public void WithdrawCash_ARC_ARB() {
    	
    	try {
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		
    		ReportManager = new ReportManager(driver);
    		Actions HideKeyboard = new Actions(driver.getDriver());
    		Thread.sleep(5000);
			driver.element().click(withDrawCashBTNIOS);
			Thread.sleep(5000);

			ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked");
			driver.element().click(selectARC);
			ReportManager.LogResult("micPass","Select the Source","Al Rajhi Capital Account is Selected as Withdraw Source");
			Thread.sleep(10000);
			//driver.getDriver().findElement(withDrawAmount).sendKeys(Integer.toString(RN));
//			driver.element().click(withDrawAmount);
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			driver.element().click(Done);
			//Thread.sleep(10000);
			ReportManager.LogResult("micPass","Enter the WithDraw Amount","WithDraw Amount entered as "+Integer.toString(RN)+" SAR");
			driver.element().click(selectBenf);
			ReportManager.LogResult("micPass","Click on Beneficiaries","Beneficiaries Link Clicked");
			driver.element().click(selectBenfARB);
			ReportManager.LogResult("micPass","Select ARB Account","ARB Account Selected Successfully");
			Thread.sleep(2000);
			driver.element().click(withDrawCashBTN);
			ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked Successfully");
			Thread.sleep(5000);
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
//			Thread.sleep(20000);
			//OtpReader.otpReader();
			Thread.sleep(5000);

			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
		    Thread.sleep(5000);
		  //  driver.element().click(NotNow);
		/*	Boolean elementstus=driver.element().isElementDisplayed(successMessage);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
			}*/
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
