package Pages.UCM.IOS;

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
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6549_DeleteCard_MasterIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6549_DeleteCard_MasterIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.name("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By DeleteCard=By.name("com.alrajhicapital:id/card_item_delete_0");
	public static final By DeleteButton=By.name("com.alrajhicapital:id/delete_button");
	public static final By NewNickName=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By gotoDashboardButton=By.xpath("//android.widget.TextView[@text='Go to Dashbaord']");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Card deleted successfully']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By TotalCashIOS= By.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item' and @label='Total Cash \uE92B']");

	
	
    public void DeleteCard_Master() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
    		Thread.sleep(5000);
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);
			Report.ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(DeleteCard);
			Report.ReportManager.LogResult("micPass","Click on Master Card Delete Button","Master Card Delete Button Clicked");
			driver.element().click(DeleteButton);
			Report.ReportManager.LogResult("micPass","Click on Yes, Delete this Card","Yes, Delete this Card Clicked");
			Thread.sleep(15000);
			utils.tapByLocation(driver,200,850);
			Boolean elementstus=driver.element().isElementDisplayed(backBTN);			
			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Card has been Deleted or not", "Card has been Deleted Successfully");						
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micPass", "Check if Card has been Deleted or not", "Error in Deleting Card");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
