package Pages.UCM.IOS;

import java.time.Duration;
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
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6536_DeleteARBAccountIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6536_DeleteARBAccountIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By selectARB= AppiumBy.accessibilityId("com.alrajhicapital:id/account_item_press_1");
	public static final By Accounts_Cards=By.name("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By AccountARB=By.name("com.alrajhicapital:id/account_item_press_0");
	public static final By DeleteAccount=By.name("com.alrajhicapital:id/secondary_button");
	public static final By NewNickName=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By DelteConfirmBTN=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/first_button\"])[2]");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'ARB')]");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By TotalCashIOS= By.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item' and @label='Total Cash \uE92B']");

	
	
    public void DeleteARBAccountIOS() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
    		Thread.sleep(5000);
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(selectARB);
			ReportManager.LogResult("micPass","Click on Existing ARB Account","Existing ARB Account Clicked");
			driver.element().click(DeleteAccount);
			ReportManager.LogResult("micPass","Click on Delete Account Button","Delete Account Button Clicked");
			driver.element().click(DelteConfirmBTN);			
			ReportManager.LogResult("micPass","Click on Yes, delete this Account Button","Yes, delete this Account Button Clicked");
			
			//System.out.println("GetText:"+driver.getDriver().findElement(AccountARB).getText());
			Thread.sleep(10000);
			//Boolean elementstus=driver.element().isElementDisplayed(AccountARB);		
			 Boolean elementstus = null;
			    try {
					if(driver.getDriver().findElement(AccountARB).isDisplayed()) {
						elementstus=false;
					}
						
				} catch (Exception e) {
					// TODO: handle exception
					elementstus=true;
				}	
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if ARB Account has been Deleted or not", "ARB Account has been Deleted Successfully");				
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				//driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if ARB Account has been Deleted or not", "Error in Deleting ARB Account");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
