package Pages.Regression.UCM.Android;

import Helper.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;

public class DeleteAccount {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public DeleteAccount(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By DeleteAccount=By.id("com.alrajhicapital:id/secondary_button");
	public static final By saveBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By selectAccouny=By.id("com.alrajhicapital:id/account_item_press_");
	public static final By DelteConfirmBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'ARB')]");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	 private By AccountName(String Index) {
	        return By.id("com.alrajhicapital:id/account_item_press_"+Index);
	    }
	 private By successMessage(String AccountName) {
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				return By.xpath("//android.widget.TextView[@text='" + AccountName + "']");
			} else {
				//return By.name("com.alrajhicapital:id/account_item_press_" + AccountName);
				return By.xpath("//XCUIElementTypeStaticText[@label='"+AccountName+"']");
			}
		}
    public void deleteAccount(String AccountName, String Index) {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
    		if (BaseTest.device.equalsIgnoreCase("Android")) {
    			driver.element().click(TotalCash);
    			Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}else {
				Actions HideKeyboard = new Actions(driver.getDriver());
				driver.element().click(TotalCash);
				Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}
			driver.element().click(Accounts_Cards);
			Report.ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			if (BaseTest.device.equalsIgnoreCase("Android")) {
			//driver.element().touch().swipeElementIntoView(AccountName);
				driver.element().click(AccountName("0"));
			//driver.element().click(AccountName(AccountName));
			}else {
				driver.element().click(successMessage(AccountName));
			}
			Report.ReportManager.LogResult("micPass","Click on Existing "+AccountName+" Account","Existing "+AccountName+" Account Clicked");
			driver.element().click(DeleteAccount);
			Report.ReportManager.LogResult("micPass","Click on Delete Account Button","Delete Account Button Clicked");
			if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().click(DelteConfirmBTN);
			}else {
				driver.element().click(DelteConfirmBTN);
				//List<WebElement> elements = driver.getDriver().findElements(DelteConfirmBTNIOS);

//				elements.getLast().click();
			//driver.element().click(DelteConfirmBTNIOS);
			}
			Report.ReportManager.LogResult("micPass","Click on Yes, delete this Account Button","Yes, delete this Account Button Clicked");
			
			
			Boolean elementstus;
			try {
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					elementstus = driver.getDriver().findElement(AccountName(AccountName)).isDisplayed();
				}else {
					elementstus = driver.getDriver().findElement(successMessage(Index)).isDisplayed();
				}
				
			} catch (Exception e) {
				elementstus=false;
				e.printStackTrace();
			}			
			
			if (elementstus == false) {
				Report.ReportManager.LogResult("micPass", "Check if ARB Account has been Deleted or not", AccountName+" Account has been Deleted Successfully");
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				Report.ReportManager.LogResult("micFail", "Check if ARB Account has been Deleted or not", "Error in Deleting Account");
			}
			
		} catch (Exception e) {
			Report.ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
