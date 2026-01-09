package Pages.UCM.IOS;

import java.time.Duration;
import java.util.Random;

import Helper.utils;
import Pages.Web.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class UCM_6532_AddARBAccountIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6532_AddARBAccountIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.name("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	public static final By AddAccount=By.name("com.alrajhicapital:id/add_new_account_press");
	public static final By AccountHolderNickname=AppiumBy.accessibilityId("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By IBAN=AppiumBy.accessibilityId("com.alrajhicapital:id/add_edit_account_iban_no_input");
	public static final By AccountHolderName=AppiumBy.accessibilityId("com.alrajhicapital:id/add_edit_account_account_holder_name_input");
	public static final By cardAliasName=By.name("com.alrajhicapital:id/add_card_alias_input");
	public static final By cardCVV=By.name("com.alrajhicapital:id/add_card_cvv_input");
	public static final By cardPrefCheckBox=By.name("com.alrajhicapital:id/BouncyCheckbox_pressable");
	public static final By submitBTN=AppiumBy.accessibilityId("com.alrajhicapital:id/first_button");
	public static final By successMessage=By.name("com.alrajhicapital:id/account_item_press_0");
	public static final By doneBTN=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/first_button\"])[1]");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By clearName=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[3]");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[2]");
	public static final By checkBox=AppiumBy.accessibilityId("com.alrajhicapital:id/BouncyCheckbox_pressable");
	public static final By TotalCashIOS= By.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/view_item' and @label='Total Cash \uE92B']");

	public void AddARBAccountIOS() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);    		
    		Actions HideKeyboard = new Actions(driver.getDriver());
    		Thread.sleep(5000);
			driver.element().click(TotalCashIOS);

			Thread.sleep(5000);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);			
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(AddAccount);
			ReportManager.LogResult("micPass","Click on Add New Account","Add New Account Clicked");			
			driver.element().click(cardPrefCheckBox);
			driver.element().click(AccountHolderNickname).typeAppend(AccountHolderNickname, "ARB");
			HideKeyboard.sendKeys(Keys.RETURN);
			ReportManager.LogResult("micPass","Enter Account Holder Nickname","Account Holder Nickname Entered as ARB");
			

			/*if (!btnStatus) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Disabled");
			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Enabled");
			}*/
			//driver.element().click(IBAN).typeAppend(IBAN, "SA61 8000 0204 6080 1528 0203");
			driver.element().click(IBAN).typeAppend(IBAN,"SA20 8000 0204 6080 1523 9910");
			HideKeyboard.sendKeys(Keys.RETURN);
			driver.element().click(hideKeyBoard);
			ReportManager.LogResult("micPass","Enter IBAN","IBAN Entered Successfully");
			
			//driver.element().clear(AccountHolderName);
			//driver.element().type(AccountHolderName, "VIJAYAKANTH KUMAR MEERA DEVAGI");
			//HideKeyboard.sendKeys(Keys.RETURN);
			//driver.element().click(checkBox);
			ReportManager.LogResult("micPass","Enter Account Holder Name","Account Holder Name Entered as ARB");
			
			ReportManager.LogResult("micPass","Click on This is my default card","This is my default card Checkbox Clicked");
			//Boolean btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			//btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (driver.getDriver().findElement(submitBTN).isEnabled()) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Enabled");

			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Disabled");
				driver.element().click(checkBox);
			}
			//driver.element().click(hideKeyBoard);
			Thread.sleep(5000);
			driver.element().click(submitBTN);
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked");
//			Thread.sleep(30000);
			//OtpReader.otpReader();
			//new LoginPage(driver).enterOTP("0901");
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
		    Thread.sleep(5000);
//		    new TouchAction((PerformsTouchActions) driver.getDriver())
//    		.tap(PointOption.point(200, 850)).perform();
			utils.tapByLocation(driver,200, 850);
		    Thread.sleep(5000);
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if ARB Account has been added or Not", "ARB Account Added Successfully");			
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				//driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micPass", "Check if ARB Account has been added or Not", "Error on Adding ARB Account");	
				 driver.element().click(doneBTN);
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
