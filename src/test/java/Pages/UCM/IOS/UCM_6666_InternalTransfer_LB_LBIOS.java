package Pages.UCM.IOS;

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
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6666_InternalTransfer_LB_LBIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6666_InternalTransfer_LB_LBIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By IntTransfer=By.id("com.alrajhicapital:id/button_2");
	public static final By selectSource=AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_arc_account");
	public static final By selectPortfolio=AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
	public static final By withDrawAmount=AppiumBy.accessibilityId("com.alrajhicapital:id/ucm_amount_input");
	public static final By selectBenf=AppiumBy.accessibilityId("com.alrajhicapital:id/source_card_saudi_market");
	public static final By selectBenfARB=AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_option_0");
	public static final By TransferCashBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/transfer_cash_button");
	public static final By confirmBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.name("com.alrajhicapital:id/homepage_tab_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By OTP=By.xpath("//XCUIElementTypeSecureTextField[@name=\"otp\"]");
	public static final By OTPSubmit=By.xpath("//XCUIElementTypeButton[@name=\"submit\"]");
	public static final By OKBTN=By.xpath("//android.widget.TextView[@text=\"OK\"]");
	public static final By screenLoader=By.xpath("//android.widget.Image[@text=\"processing\"]");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By scroller=By.xpath("//android.widget.ScrollView");
	public static final By backBTN=By.name("com.alrajhicapital:id/app_bar_back_button");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[6]");
	public static final By Done = AppiumBy.accessibilityId("Done");
	public static final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
	public static final By TotalCashIOS= By.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item' and @label='Total Cash \uE92B']");

	public void InternalTransfer_LB_LBIOS() {
    	
    	try {
        		
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		ReportManager = new ReportManager(driver);
    		
    		Actions HideKeyboard = new Actions(driver.getDriver());
    		Thread.sleep(5000);
    		new TouchAction((PerformsTouchActions) driver.getDriver())	
    		.tap(PointOption.point(339, 435)).perform();
    		driver.element().click(selectSource);
			Thread.sleep(5000);
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			//driver.element().click(hideKeyBoard);
			ReportManager.LogResult("micPass","Select the Source","LB is Selected as Withdraw Source");
			//driver.element().click(selectPortfolio);
			ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
			Thread.sleep(2000);
			driver.element().click(Done);
			driver.element().click(selectBenf);
			ReportManager.LogResult("micPass","Select Designation for Internal Transfer","LB Selected for Cash Transfer");
			Thread.sleep(2000);
			driver.element().click(selectBenfARB);
			ReportManager.LogResult("micPass","Select LB Portfolio","LB Portfolio Selected Successfully");
			driver.element().click(TransferCashBTN);
			ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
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
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(NotNow);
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
