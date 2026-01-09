package Pages.UCM.Android;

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

public class UCM_6535_DeleteARBAccount {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6535_DeleteARBAccount(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By AccountARB=By.id("com.alrajhicapital:id/account_item_press_1");
	public static final By DeleteAccount=By.id("com.alrajhicapital:id/secondary_button");
	public static final By NewNickName=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By DelteConfirmBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'ARB')]");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	
	
    public void DeleteARBAccount() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(AccountARB);
			ReportManager.LogResult("micPass","Click on Existing ARB Account","Existing ARB Account Clicked");
			driver.element().click(DeleteAccount);
			ReportManager.LogResult("micPass","Click on Delete Account Button","Delete Account Button Clicked");
			driver.element().click(DelteConfirmBTN);			
			ReportManager.LogResult("micPass","Click on Yes, delete this Account Button","Yes, delete this Account Button Clicked");
			
			
			Boolean elementstus;
			try {
				elementstus = driver.getDriver().findElement(successMessage).isDisplayed();
			} catch (Exception e) {
				elementstus=false;
				e.printStackTrace();
			}			
			
			if (elementstus == false) {
				ReportManager.LogResult("micPass", "Check if ARB Account has been Deleted or not", "ARB Account has been Deleted Successfully");				
				driver.element().click(backBTN);
				driver.element().click(backBTN);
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
