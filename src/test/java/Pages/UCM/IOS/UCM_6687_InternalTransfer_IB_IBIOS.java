package Pages.UCM.IOS;

import java.util.Iterator;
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
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6687_InternalTransfer_IB_IBIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6687_InternalTransfer_IB_IBIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By IntTransfer=By.id("com.alrajhicapital:id/button_1");
	public static final By International=By.name("com.alrajhicapital:id/source_card_international_market");
	public static final By selectPortfolio=By.name("com.alrajhicapital:id/source_card_international_market_0");
	public static final By withDrawAmount=By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/ucm_amount_input\"]");
	public static final By selectBenf=By.name("com.alrajhicapital:id/source_card_international_market");
	public static final By selectBenfARB=By.name("com.alrajhicapital:id/source_card_international_market_0");
	public static final By TransferCashBTN=By.name("com.alrajhicapital:id/transfer_cash_button");
	public static final By confirmBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/confirm_button\"]");
	public static final By successMessage=By.name("com.alrajhicapital:id/homepage_tab_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By OTP=By.xpath("//XCUIElementTypeSecureTextField[@name=\"otp\"]");
	public static final By OTPSubmit=By.xpath("//XCUIElementTypeButton[@name=\"submit\"]");
	public static final By OKBTN=By.xpath("//android.widget.TextView[@text=\"OK\"]");
	public static final By screenLoader=By.xpath("//android.widget.Image[@text=\"processing\"]");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	public static final By scroller=By.xpath("//android.widget.ScrollView");
	public static final By backBTN=By.name("com.alrajhicapital:id/app_bar_back_button");
	public static final By hideKeyBoard=By.xpath("//XCUIElementTypeButton[@name=\"Done\"]");
	 public static final By NotNow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Not Now\"]");
	private final By select_source = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_source");
	private final By Select_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/select_button");
	private final By Select_destination = AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_destination");
    public void InternalTransfer_LB_LBIOS() {
    	
    	try {
        		
    		Random rand = new Random();
    		int RN=rand.nextInt(99)+100;
    		ReportManager = new ReportManager(driver);
    		Actions HideKeyboard = new Actions(driver.getDriver());
    		Thread.sleep(5000);
			driver.element().click(IntTransfer);
			ReportManager.LogResult("micPass","Click On Internal transfer","Transfer Button on Dashboard");
			driver.element().click(select_source);
			driver.element().click(International);
			Report.ReportManager.LogResult("micPass","Select the Source","IM is Selected as Withdraw Source");
			driver.element().click(selectPortfolio);
			driver.element().click(Select_Btn);
			Report.ReportManager.LogResult("micPass","Select the Portfolio","Postfolio Selected Successfully");
			utils.waitForElementToPresent(driver,withDrawAmount,10);
			driver.element().typeAppend(withDrawAmount, Integer.toString(RN));
			Thread.sleep(5000);
			driver.element().click(hideKeyBoard);
			Report.ReportManager.LogResult("micPass","Enter the WithDraw Amount","WithDraw Amount entered as "+Integer.toString(RN)+" SAR");
			driver.element().click(Select_destination);
			driver.element().click(selectBenf);
			Report.ReportManager.LogResult("micPass","Select Designation for Internal Transfer","ARC Selected for Cash Transfer");
			driver.element().click(selectBenfARB);
			driver.element().click(Select_Btn);
			Report.ReportManager.LogResult("micPass","Select IB Portfolio","IB Portfolio Selected Successfully");
			driver.element().click(TransferCashBTN);
			Report.ReportManager.LogResult("micPass","Click on Transfer Cash Button","Transfer Cash Button Clicked Successfully");
			driver.element().click(confirmBTN);
			Report.ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			Thread.sleep(5000);
			utils.tapByLocation(driver,200,850);

			if(driver.getDriver().findElement(By.xpath("(//*[@label='Trade Now'])[1]")).isDisplayed()) {
				Report.ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
			}
			else{
				Report.ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    	  
    }
}
