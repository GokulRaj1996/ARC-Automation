package Pages.UCM.Android;

import java.util.Random;

import Helper.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.ibm.db2.jcc.am.by;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;
import com.shaft.gui.element.TouchActions.SwipeDirection;
import com.shaft.tools.io.internal.ReportManagerHelper;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class UCM_6618_AddCash_ARB_IB {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6618_AddCash_ARB_IB(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By AddCashBTN=By.id("com.alrajhicapital:id/button_0");
	public static final By selectARC=By.id("com.alrajhicapital:id/source_card_arb_account");
	public static final By selectAccount=By.id("com.alrajhicapital:id/transfer_option_0");
	public static final By withDrawAmount=By.id("com.alrajhicapital:id/ucm_amount_input");
	public static final By selectBenf=By.id("com.alrajhicapital:id/source_card_international_market");
	public static final By selectBenfARB=By.xpath("//android.widget.TextView[contains(@text,' - SAR')]");
	public static final By TransferCashBTN=By.xpath("//android.widget.TextView[@text='Transfer Cash']");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'Your cash transfer has been sent successfully')]");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
	
	
    public void AddCash_ARB_IB() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
//    		Thread.sleep(10000);
			utils.waitForElementToPresent(driver,AddCashBTN,10);
			driver.element().click(AddCashBTN);
			ReportManager.LogResult("micPass","Click on Add Cash Button","Add Cash Button Clicked");
			driver.element().click(selectARC);
			Report.ReportManager.LogResult("micPass","Select the Source","ARB Account is Selected as Source");
			driver.element().click(selectAccount);
			Report.ReportManager.LogResult("micPass","Select the ARB Account","ARB Account is Selected from the List");
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			Report.ReportManager.LogResult("micPass","Enter the Add Cash Amount","Add Cash Amount entered as "+Integer.toString(RN)+" SAR");
			Thread.sleep(20000);
			driver.element().touch().swipeElementIntoView("International Portfolios");
			driver.element().click(selectBenf);
			Report.ReportManager.LogResult("micPass","Select Designation for Internal Transfer","International Portfolios Selected for Cash Transfer");
			driver.element().click(selectBenfARB);
			Report.ReportManager.LogResult("micPass","Select IM Portfolio","IM Portfolio Selected Successfully");
			driver.element().click(TransferCashBTN);
			Report.ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
			driver.element().click(confirmBTN);
			Report.ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
//			Thread.sleep(20000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
			actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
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
