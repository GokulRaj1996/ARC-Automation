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

public class AddAccount {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public AddAccount(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By AddAccount=By.id("com.alrajhicapital:id/add_new_account_press");
	public static final By AccountHolderNickname=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By IBAN=By.id("com.alrajhicapital:id/add_edit_account_iban_no_input");
	public static final By close=By.id("com.alrajhicapital:id/add_edit_account_account_holder_name_input_close");
	public static final By AccountHolderName=By.id("com.alrajhicapital:id/add_edit_account_account_holder_name_input");
	public static final By cardAliasName=AppiumBy.accessibilityId("com.alrajhicapital:id/add_card_alias_input");
	public static final By cardCVV=AppiumBy.accessibilityId("com.alrajhicapital:id/add_card_cvv_input");
	public static final By cardPrefCheckBox=By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
	public static final By submitBTN=By.id("com.alrajhicapital:id/first_button");
	public static final By submitBTNIOS=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/first_button\"])[2]");	
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='ARB']");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By AccountStatus=By.xpath("//android.widget.TextView[@text='ARB']/../android.view.ViewGroup/android.widget.TextView");
	public static final By exceptionDetails=By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"]");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[2]");
	
	private By checkException(String AccountName) {
        return By.xpath("//android.widget.TextView[@text='"+AccountName+"']/../../android.view.ViewGroup/android.view.ViewGroup/android.widget.TextView[@content-desc=\"com.alrajhicapital:id/i\"]");
    }
	
	private By successMessage(String AccountName) {
		if (BaseTest.device.equalsIgnoreCase("Android")) {
			return By.xpath("//android.widget.TextView[@text='" + AccountName + "']");
		} else {
			return By.xpath("//XCUIElementTypeStaticText[@label='"+AccountName+"']");
		}
	}
	
	private By AccountStatus(String AccountName) {
		if (BaseTest.device.equalsIgnoreCase("Android")) {
			return By.xpath("//android.widget.TextView[@text='"+AccountName+"']/../android.view.ViewGroup/android.widget.TextView");
		}else {
			return By.name("com.alrajhicapital:id/account_item_press_"+AccountName);
		}
        
    }
	 public void hideKeyBoard() {
		  if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().touch().hideNativeKeyboard();
			}else {
				driver.element().click(hideKeyBoard);
			}
	  }
	
    public void AddAccount(String AccountName,String AccountIBAN,String Index) {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
			if (BaseTest.device.equalsIgnoreCase("Android")) {
    			driver.element().click(TotalCash);
    			Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}else {
				Actions HideKeyboard = new Actions(driver.getDriver());
	    		Thread.sleep(10000);
				driver.element().click(TotalCash);

	    		Report.ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			}
			driver.element().click(Accounts_Cards);
			Report.ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(AddAccount);
			Report.ReportManager.LogResult("micPass","Click on Add New Account","Add New Account Clicked");
			driver.element().click(close);
			driver.element().click(AccountHolderNickname).typeAppend(AccountHolderNickname, AccountName);
			Thread.sleep(2000);
			hideKeyBoard();
			Report.ReportManager.LogResult("micPass","Enter Account Holder Nickname","Account Holder Nickname Entered as "+AccountName);
			driver.element().click(IBAN).typeAppend(IBAN, AccountIBAN);
			hideKeyBoard();
			Report.ReportManager.LogResult("micPass","Enter IBAN",AccountIBAN+" IBAN Entered Successfully");
			Boolean btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (!btnStatus) {
				Report.ReportManager.LogResult("micPass","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Disabled");
			}else {
				Report.ReportManager.LogResult("micFail","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Enabled");
			}
			if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().click(AccountHolderName).typeAppend(AccountHolderName, "VIJAYAKANTH KUMAR MEERA DEVAGI");
			hideKeyBoard();			
			Report.ReportManager.LogResult("micPass","Enter Account Holder Name","Account Holder Name Entered Successfully");
			}
			driver.element().click(cardPrefCheckBox);
			Report.ReportManager.LogResult("micPass","Click on I am the owner of this account","I am the owner of this account Checkbox Clicked");
			hideKeyBoard();
			btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (btnStatus) {
				Report.ReportManager.LogResult("micPass","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Enabled");

			}else {
				Report.ReportManager.LogResult("micFail","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Disabled");
			}
			if (BaseTest.device.equalsIgnoreCase("Android")) {
			driver.element().click(submitBTN);
			}else {
			driver.element().click(submitBTNIOS);
			}
			Report.ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked");
//			Thread.sleep(30000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
		    if (BaseTest.device.equalsIgnoreCase("Android")) {
		    Report.ReportManager.clickOk();
		    driver.element().click(doneBTN);
		    driver.element().touch().swipeElementIntoView(AccountName);
		    }else {
//		    	Thread.sleep(10000);
//			    new TouchAction((PerformsTouchActions) driver.getDriver())
//	    		.tap(PointOption.point(200, 850)).perform();
				utils.tapByLocation(driver,200, 850);
			    Thread.sleep(5000);
		    }
			//Boolean 		
			Boolean elementstus=false;		
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().touch().swipeElementIntoView(AccountName);
				elementstus=driver.element().isElementDisplayed(successMessage(AccountName));
			}else {
				elementstus=driver.element().isElementDisplayed(successMessage(AccountName));
			}
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if "+AccountName+" Account has been added or Not", AccountName+" Account Added Successfully");	
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					System.out.println("AfterBack");
					Thread.sleep(5000);
					driver.element().click(TotalCash);
	    			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
	    			driver.element().click(Accounts_Cards);
					driver.element().touch().swipeElementIntoView(AccountName);
			        Thread.sleep(5000);
			        String Account_Status=driver.element().getText(AccountStatus(AccountName));
					System.out.println(Account_Status);
					ReportManager.LogResult("micPass", "Verify the Account Status", "Account Status is : "+Account_Status);
					try {
						elementstus=driver.getDriver().findElement(checkException(AccountName)).isDisplayed();
					} catch (Exception e) {
						// TODO: handle exception
						elementstus=false;
					}
					if (elementstus==true) {
						driver.element().click(checkException(AccountName));
						String exception=driver.element().getText(exceptionDetails);
						ReportManager.LogResult("micPass", "Verify the Exception if any ", "We have Exception : "+exception);
						
					}
					BaseTest.executionStatus="Success";
				}else {
					Actions HideKeyboard = new Actions(driver.getDriver());
		    		Thread.sleep(10000);
		    		new TouchAction((PerformsTouchActions) driver.getDriver())	
		    		.tap(PointOption.point(300, 300)).perform(); 
		    		ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
		    		BaseTest.executionStatus="Success";
				}
				
				
				
			}else {
				ReportManager.LogResult("micFail", "Check if ARB Account has been added or Not", "Error on Adding ARB Account");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
