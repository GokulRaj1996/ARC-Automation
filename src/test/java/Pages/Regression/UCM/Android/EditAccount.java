package Pages.Regression.UCM.Android;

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
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class EditAccount {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public EditAccount(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By AccountARB=By.xpath("//android.widget.TextView[@text='ARB']");
	public static final By EditNickName=By.id("com.alrajhicapital:id/first_button");
	public static final By NewNickName=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By saveBTNIOS=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/first_button\"])[2]");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='ARBTest']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	 private By AccountName(String Index) {
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				return By.id("com.alrajhicapital:id/account_item_press_"+Index);
			} else {
				return AppiumBy.accessibilityId("com.alrajhicapital:id/account_item_press_"+Index);
			}
	    }
	 private By successMessage(String NewNickName) {
	        return By.xpath("//android.widget.TextView[@text='"+NewNickName+"']");
	    }
    public void Edit_Accounts(String AccountName, String New_Nick_Name,String Index) {
    	
    	try {
    		Thread.sleep(10000);
    		ReportManager = new ReportManager(driver);    		
    		if (BaseTest.device.equalsIgnoreCase("Android")) {
    			driver.element().click(TotalCash);
    			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}else {
				Actions HideKeyboard = new Actions(driver.getDriver());
	    		Thread.sleep(10000);
				driver.element().click(TotalCash);

				ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}
			driver.element().click(Accounts_Cards);
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().click(AccountName(Index));
			}else {
			driver.element().click(AccountName(Index));
			}
			ReportManager.LogResult("micPass","Click on Existing "+AccountName+" Account","Existing "+AccountName+" Account Clicked");
			driver.element().click(EditNickName);
			ReportManager.LogResult("micPass","Click on Edit Nick Name","Edit Nick Name Clicked");			
			driver.element().click(NewNickName).typeAppend(NewNickName, New_Nick_Name);
			ReportManager.LogResult("micPass","Enter New Account Nick Name","New Account Nick Name Entered as "+New_Nick_Name);	
			
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().click(saveBTN);	
			}else {
				driver.element().click(saveBTNIOS);
			}
			ReportManager.LogResult("micPass","Click on Save Button","Save Button Clicked");
				
			Boolean elementstus;
			try {
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					elementstus = driver.element().isElementDisplayed(successMessage(New_Nick_Name));	
				}else {
					elementstus = driver.getDriver().findElement(backBTN).isDisplayed();
				}
				
			} catch (Exception e) {
				elementstus=false;
				e.printStackTrace();
			}	
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if ARB Nick Name Changed Or Not", "ARB Nick Name Changed Successfully");						
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if ARB Nick Name Changed Or Not", "Error in Chnage ARB Nick Name");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
