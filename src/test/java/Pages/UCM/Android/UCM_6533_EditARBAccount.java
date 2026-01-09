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

public class UCM_6533_EditARBAccount {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6533_EditARBAccount(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.xpath("//android.widget.TextView[@text='Accounts & Cards']");
	public static final By AccountARB=By.xpath("//android.widget.TextView[@text='ARB']");
	public static final By EditNickName=By.id("com.alrajhicapital:id/first_button");
	public static final By NewNickName=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By confirmBTN=By.id("com.alrajhicapital:id/confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='ARBTest']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	
	
    public void ChnageARBNickName() {
    	
    	try {
    		Thread.sleep(30000);        		
    		ReportManager = new ReportManager(driver);    		
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(AccountARB);
			ReportManager.LogResult("micPass","Click on Existing ARB Account","Existing ARB Account Clicked");
			driver.element().click(EditNickName);
			ReportManager.LogResult("micPass","Click on Edit Nick Name","Edit Nick Name Clicked");			
			driver.element().click(NewNickName).type(NewNickName, "ARBTest");
			ReportManager.LogResult("micPass","Enter New Account Nick Name","New Account Nick Name Entered as ARBTest");	
			driver.element().click(saveBTN);
			ReportManager.LogResult("micPass","Click on Save Button","Save Button Clicked");
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			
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
