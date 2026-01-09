package Pages.Regression.UCM.Android;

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
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class DeleteCard {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public DeleteCard(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By DeleteCard=By.xpath("//android.widget.TextView[@text='Master']/../../android.widget.TextView");
	public static final By DeleteCardIOS=By.name("com.alrajhicapital:id/card_item_delete_0");
	public static final By DeleteButton=By.id("com.alrajhicapital:id/delete_button");
	public static final By NewNickName=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By gotoDashboardButton=By.xpath("//android.widget.TextView[@text='Go to Dashbaord']");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Card deleted successfully']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By gotoDashboard=By.xpath("//android.widget.TextView[@text='Go to Dashboard']");
	
	private By DeleteCardLocator(String CardType) {
        return By.xpath("//android.widget.TextView[@text='"+CardType+"']/../../android.widget.TextView");
    }
	
    public void DeleteCard(String CardType) {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
    		if (BaseTest.device.equalsIgnoreCase("Android")) {
    			driver.element().click(TotalCash);
    			Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}else {
				Actions HideKeyboard = new Actions(driver.getDriver());
//	    		Thread.sleep(10000);
				driver.element().click(TotalCash);
	    		ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}
			
			driver.element().click(Accounts_Cards);
			Report.ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().click(DeleteCardLocator(CardType));
			Report.ReportManager.LogResult("micPass","Click on "+CardType+" Card Delete Button",CardType+" Card Delete Button Clicked");
			}else {
				driver.element().click(DeleteCardIOS);
				Report.ReportManager.LogResult("micPass","Click on "+CardType+" Card Delete Button",CardType+" Card Delete Button Clicked");
			}
			driver.element().click(DeleteButton);
			Report.ReportManager.LogResult("micPass","Click on Yes, Delete this Card","Yes, Delete this Card Clicked");
			Boolean elementstus=false;		
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				 elementstus=driver.element().isElementDisplayed(successMessage);
			}else {
				utils.tapByLocation(driver,200,850);
				elementstus=driver.element().isElementDisplayed(backBTN);
			}
						
			
			if (elementstus == true) {
				Report.ReportManager.LogResult("micPass", "Check if Card has been Deleted or not", "Card has been Deleted Successfully");
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					driver.element().click(gotoDashboard);
				}				
			    Thread.sleep(5000);
			    driver.element().click(backBTN);
			    driver.element().click(backBTN);
			    BaseTest.executionStatus="Success";
			}else {
				Report.ReportManager.LogResult("micFail", "Check if Card has been Deleted or not", "Error in Deleting Card");
			}
			
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
