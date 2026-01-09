package Pages.UCM.Android;

import java.util.Iterator;
import java.util.Random;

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

public class UCM_6688_InternalTransfer_IB_IB {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6688_InternalTransfer_IB_IB(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By IntTransfer=By.id("com.alrajhicapital:id/button_2");
	public static final By selectSource=By.id("com.alrajhicapital:id/source_card_international_market");
	public static final By selectCard=By.xpath("//android.widget.TextView[@text='Visa']");
	public static final By withDrawAmount=By.id("com.alrajhicapital:id/ucm_amount_input");
	public static final By selectBenf=By.id("com.alrajhicapital:id/source_card_international_market");
	public static final By selectBenfARB=By.xpath("//android.widget.TextView[contains(@text,' - USD')]");
	public static final By selectBenfDesc=By.xpath("//android.widget.TextView[contains(@text,'C004096174 - AED')]");
	public static final By TransferCashBTN=By.xpath("(//android.widget.TextView[@text='Transfer Cash'])[2]");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'Your cash transfer has been sent successfully')]");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By OTP=By.xpath("//android.widget.EditText");
	public static final By OTPSubmit=By.xpath("//android.widget.Button[@text=\"submit\"]");
	public static final By OKBTN=By.xpath("//android.widget.TextView[@text=\"OK\"]");
	public static final By screenLoader=By.xpath("//android.widget.Image[@text=\"processing\"]");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By scroller=By.xpath("//android.widget.ScrollView");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
    public void InternalTransfer_IB_IB() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		Thread.sleep(10000);
			driver.element().click(IntTransfer);
			ReportManager.LogResult("micPass","Click on Internal Transfer Button","Internal Transfer Button Clicked");
			Thread.sleep(20000);
			driver.element().click(selectSource);
			ReportManager.LogResult("micPass","Select the Source","International Market is Selected as Source");
			driver.element().click(selectBenfARB);
			ReportManager.LogResult("micPass","Select IB Portfolio","IB Portfolio Selected Successfully");			
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the Internal Transfer Amount","Internal Transfer Amount entered as "+Integer.toString(RN)+" SAR");
			Thread.sleep(20000);
			driver.element().touch().swipeElementIntoView("International Portfolios");
			driver.element().click(selectBenf);
			ReportManager.LogResult("micPass","Select Designation for Internal Transfer","International Portfolios Selected for Cash Transfer");
			driver.touch().swipeElementIntoView(scroller, selectBenfDesc, SwipeDirection.DOWN);
			driver.element().click(selectBenfDesc);
			ReportManager.LogResult("micPass","Select IM Portfolio","IM Portfolio Selected Successfully");
			driver.element().click(TransferCashBTN);
			ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			Thread.sleep(5000);
			
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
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
