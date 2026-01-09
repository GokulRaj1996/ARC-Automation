package Pages.UCM.IOS;

import java.util.Random;

import Helper.utils;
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

public class UCM_6586_WithdrawCash_AM_NonARBIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6586_WithdrawCash_AM_NonARBIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By withDrawBTN=By.id("com.alrajhicapital:id/button_1");
	public static final By selectLB=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/source_card_investment_fund\"]\n");
	public static final By selectPortfolio=By.name("com.alrajhicapital:id/transfer_option_0");
	public static final By withDrawAmount=By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/ucm_amount_input\"]");
	public static final By selectBenf=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/source_card_beneficiary_account\"]");
	public static final By selectBenfARB=By.name("com.alrajhicapital:id/transfer_option_0");
	public static final By withDrawCashBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/withdraw_cash_ucm\"]");
	public static final By confirmBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/confirm_button\"]");
	public static final By successMessage=By.name("com.alrajhicapital:id/homepage_tab_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[6]");
	 public static final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
	public static final By withDrawCashBTNIOS=AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/button_1\"]");

	public void WithdrawCash_AM_NonARB() {
    	
    	try {
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		
    		ReportManager = new ReportManager(driver);
    		Actions HideKeyboard = new Actions(driver.getDriver());
    		Thread.sleep(5000);
			driver.element().click(withDrawCashBTNIOS);
			Report.ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked");
			driver.element().click(selectLB);
			Report.ReportManager.LogResult("micPass","Select the Source","AM is Selected as Withdraw Source");
			driver.element().click(selectPortfolio);
			Report.ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
			utils.waitForElementToPresent(driver,withDrawAmount,10);
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			driver.element().click(hideKeyBoard);
			Report.ReportManager.LogResult("micPass","Enter the WithDraw Amount","WithDraw Amount entered as "+Integer.toString(RN)+" SAR");
			driver.element().click(selectBenf);
			Report.ReportManager.LogResult("micPass","Click on Beneficiaries","Beneficiaries Link Clicked");
			driver.element().click(selectBenfARB);
			Report.ReportManager.LogResult("micPass","Select Non ARB Account","Non ARB Account Selected Successfully");
			driver.element().click(withDrawCashBTN);
			Report.ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked Successfully");
			driver.element().click(confirmBTN);
			Report.ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
//			Thread.sleep(20000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
		    Thread.sleep(10000);
			utils.tapByLocation(driver,200,850);
		  //  driver.element().click(NotNow);
//		    for (int i = 0; i < 2; i++) {
//				try {
//					if (driver.getDriver().findElement(NotNow).isDisplayed()) {
//						 driver.element().click(NotNow);
//						 break;
//					}						
//					
//				} catch (Exception e) {
//					Thread.sleep(5000);
//					e.printStackTrace();
//					break;					
//				}
//			}
		    
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				Report.ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
				BaseTest.executionStatus="Success";
			}else {
				Report.ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
			}
			
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
