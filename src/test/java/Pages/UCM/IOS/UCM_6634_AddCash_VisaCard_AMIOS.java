package Pages.UCM.IOS;

import java.util.Iterator;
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
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6634_AddCash_VisaCard_AMIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6634_AddCash_VisaCard_AMIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By AddCashBTN=By.id("com.alrajhicapital:id/button_0");
	public static final By selectSource=By.name("com.alrajhicapital:id/source_card_credit_cards");
	public static final By selectCard=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\"])[26]");
	public static final By withDrawAmount=By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/ucm_amount_input\"]");
	public static final By selectBenf=By.name("com.alrajhicapital:id/source_card_investment_fund");
	public static final By selectBenfARB=By.name("com.alrajhicapital:id/transfer_option_0");
	public static final By TransferCashBTN=By.name("com.alrajhicapital:id/transfer_cash_button");
	public static final By confirmBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/confirm_button\"]");
	public static final By successMessage=By.name("com.alrajhicapital:id/homepage_tab_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By OTP=By.xpath("//XCUIElementTypeSecureTextField[@name=\"otp\"]");
	public static final By OTPSubmit=By.xpath("//XCUIElementTypeButton[@name=\"submit\"]");
	public static final By OKBTN=By.xpath("//android.widget.TextView[@text=\"OK\"]");
	public static final By screenLoader=By.xpath("//android.widget.Image[@text=\"processing\"]");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[6]");
	public static final By backBTN=By.name("com.alrajhicapital:id/app_bar_back_button");
    public void AddCash_VisaCard_AMIOS() {
    	
    	try {
        		
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		ReportManager = new ReportManager(driver);
    		
    		Actions HideKeyboard = new Actions(driver.getDriver());
    		Thread.sleep(5000);
			driver.element().click(AddCashBTN);

			ReportManager.LogResult("micPass","Click on Add Cash Button","Add Cash Button Clicked");
			driver.element().click(selectSource);
			ReportManager.LogResult("micPass","Select the Source","Credit Card / Mada is Selected as Source");
			driver.element().click(selectCard);
			ReportManager.LogResult("micPass","Select the Card","Master card is Selected from the List");			
			Thread.sleep(10000);
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			Thread.sleep(5000);
			driver.element().click(hideKeyBoard);
			ReportManager.LogResult("micPass","Enter the WithDraw Amount","WithDraw Amount entered as 100 SAR");
			driver.element().click(selectBenf);
			ReportManager.LogResult("micPass","Select Designation for Add Cash","AM Selected for Cash Transfer");
			driver.element().click(selectBenfARB);
			ReportManager.LogResult("micPass","Select AM Portfolio","AM Portfolio Selected Successfully");
			driver.element().click(TransferCashBTN);
			ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
//			driver.element().click(TransferCashBTN);
//			driver.element().click(confirmBTN);
			Thread.sleep(5000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys("123").perform();
		    ReportManager.LogResult("micPass","Enter CVV","CVV Entered Successfully");
//		    driver.element().click(confirmBTN);
//			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
		    driver.element().typeAppend(OTP, "123123");
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Transaction OTP","Transaction OTP Entered Successfully");
			driver.element().click(OTPSubmit);
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
			//driver.element().click(OKBTN);
			Thread.sleep(30000);
			//System.out.println(driver.getDriver().findElement(successMessage).isDisplayed());
			for (int i = 0; i < 10; i++) {
				try {
					if (driver.getDriver().findElement(screenLoader).isDisplayed()) {
						Thread.sleep(10000);
						System.out.println("InsideCondition");
					}
						
					
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					break;
					
				}
			}
			Thread.sleep(5000);
		    new TouchAction((PerformsTouchActions) driver.getDriver())	
    		.tap(PointOption.point(200, 850)).perform();
		    Thread.sleep(5000);
		    Boolean elementstus = null;
		    try {
				if(driver.getDriver().findElement(TransferCashBTN).isDisplayed()) {
					elementstus=false;
				}
					
			} catch (Exception e) {
				// TODO: handle exception
				elementstus=true;
			}
			//elementstus=driver.element().isElementDisplayed(TransferCashBTN);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				 driver.element().click(backBTN);
				Thread.sleep(5000);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
