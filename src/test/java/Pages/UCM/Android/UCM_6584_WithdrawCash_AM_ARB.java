package Pages.UCM.Android;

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

public class UCM_6584_WithdrawCash_AM_ARB {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6584_WithdrawCash_AM_ARB(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By withDrawBTN=By.id("com.alrajhicapital:id/button_1");
	public static final By selectLB=By.id("com.alrajhicapital:id/source_card_investment_fund");
	public static final By selectPortfolio=By.id("com.alrajhicapital:id/transfer_option_0");
	public static final By withDrawAmount=By.id("com.alrajhicapital:id/ucm_amount_input");
	public static final By selectBenf=By.id("com.alrajhicapital:id/source_card_arb_account");
	public static final By selectBenfARB=By.id("com.alrajhicapital:id/transfer_option_0");
	public static final By withDrawCashBTN=By.xpath("(//android.widget.TextView[@text='Withdraw Cash'])[2]");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'Your cash transfer has been sent successfully')]");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
	
	
    public void WithdrawCash_AM_ARB() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		Random rand = new Random();
    		int RN=rand.nextInt(199);
//    		Thread.sleep(10000);
			utils.waitForElementToPresent(driver,withDrawBTN,10);
			driver.element().click(withDrawBTN);
			Report.ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked");
			driver.element().click(selectLB);
			Report.ReportManager.LogResult("micPass","Select the Source","Investment Fund is Selected as Withdraw Source");
			driver.element().click(selectPortfolio);
			Report.ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			Report.ReportManager.LogResult("micPass","Enter the WithDraw Amount","WithDraw Amount entered as "+Integer.toString(RN)+" SAR");
			driver.element().click(selectBenf);
			Report.ReportManager.LogResult("micPass","Click on Beneficiaries","Beneficiaries Link Clicked");
			driver.element().click(selectBenfARB);
			Report.ReportManager.LogResult("micPass","Select ARB Account","ARB Account Selected Successfully");
			driver.element().click(withDrawCashBTN);
			Report.ReportManager.LogResult("micPass","Click on Withdraw Button","Withdraw Button Clicked Successfully");
			driver.element().click(confirmBTN);
			Report.ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
//			Thread.sleep(20000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
			Report.ReportManager.closeSurvey();
		    Boolean elementstus;
		    Thread.sleep(3000);
		    try {
				elementstus=driver.getDriver().findElement(okBTN).isDisplayed();
				if (elementstus) {
					driver.getDriver().findElement(okBTN).click();
				}
			} catch (Exception e) {
				// TODO: handle exception
			}
			elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				Report.ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
				try {
					elementstus=driver.getDriver().findElement(okBTN).isDisplayed();
					if (elementstus) {
						driver.getDriver().findElement(okBTN).click();
					}
				} catch (Exception e) {
					// TODO: handle exception
				}
				driver.element().click(doneBTN);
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
