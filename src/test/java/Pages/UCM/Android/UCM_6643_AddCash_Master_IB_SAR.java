package Pages.UCM.Android;

import java.util.Iterator;
import java.util.Random;

import io.appium.java_client.AppiumBy;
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

public class UCM_6643_AddCash_Master_IB_SAR {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6643_AddCash_Master_IB_SAR(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By AddCashBTN=By.id("com.alrajhicapital:id/button_0");
	public static final By selectSource=By.id("com.alrajhicapital:id/source_card_credit_cards");
	public static final By selectCard=By.xpath("//android.widget.TextView[@text='Visa']");
	public static final By withDrawAmount=By.id("com.alrajhicapital:id/ucm_amount_input");
	public static final By selectBenf=By.id("com.alrajhicapital:id/source_card_international_market");
	public static final By selectBenfARB=By.xpath("//android.widget.TextView[contains(@text,' - SAR')]");
	public static final By TransferCashBTN=By.xpath("//android.widget.TextView[@text='Transfer Cash']");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'added money to your Alrajhi capital account successfully')]");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By OTP=By.xpath("//android.widget.EditText");
	public static final By OTPSubmit=By.xpath("//android.widget.Button[@text=\"submit\"]");
	public static final By OKBTN=By.xpath("//android.widget.TextView[@text=\"OK\"]");
	public static final By screenLoader=By.xpath("//android.widget.Image[@text=\"processing\"]");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By scroller=By.xpath("//android.widget.ScrollView");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By okBTN=By.xpath("//android.widget.TextView[@text='Ok']");
	public static final By Done = AppiumBy.accessibilityId("Done");

	public void AddCash_Visa_IB_SAR() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		Thread.sleep(10000);
			driver.element().click(AddCashBTN);
			ReportManager.LogResult("micPass","Click on Add Cash Button","Add Cash Button Clicked");
			driver.element().click(selectSource);
			ReportManager.LogResult("micPass","Select the Source","Credit Card / Mada is Selected as Source");
			driver.element().click(selectCard);
			ReportManager.LogResult("micPass","Select the Card","Master card is Selected from the List");			
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Add Cash Amount","Add Cash Amount entered as "+Integer.toString(RN)+" SAR");
			Thread.sleep(20000);
			driver.element().touch().swipeElementIntoView("International Portfolios");
			driver.element().click(selectBenf);
			ReportManager.LogResult("micPass","Select Designation for Add Cash","International Portfolios Selected for Cash Transfer");
			driver.touch().swipeElementIntoView(scroller, selectBenfARB, SwipeDirection.DOWN);
			driver.element().click(selectBenfARB);
			ReportManager.LogResult("micPass","Select IM Portfolio","IM Portfolio Selected Successfully");
			driver.element().click(TransferCashBTN);
			ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
			driver.element().click(Done);

			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			Thread.sleep(5000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys("123").perform();
		    ReportManager.LogResult("micPass","Enter CVV","CVV Entered Successfully");
//		    driver.element().click(confirmBTN);
//			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
		    driver.element().type(OTP, "123123");
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Transaction OTP","Transaction OTP Entered Successfully");
			driver.element().click(OTPSubmit);
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
			//driver.element().click(OKBTN);
			Thread.sleep(20000);
			//System.out.println(driver.getDriver().findElement(successMessage).isDisplayed());
			for (int i = 0; i < 10; i++) {
				try {
					if (driver.getDriver().findElement(screenLoader).isDisplayed()) {
						Thread.sleep(10000);						
					}				
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					break;
					
				}
			}
			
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
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(gotoDashboard);
			    Thread.sleep(5000);
			    driver.element().click(backBTN);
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
