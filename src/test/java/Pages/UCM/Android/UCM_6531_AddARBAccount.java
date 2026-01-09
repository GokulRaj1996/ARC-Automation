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

public class UCM_6531_AddARBAccount {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6531_AddARBAccount(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.xpath("//android.widget.TextView[@text='Accounts & Cards']");
	public static final By AddAccount=By.xpath("//android.widget.TextView[@text='Add New Account']");
	public static final By AccountHolderNickname=By.id("com.alrajhicapital:id/add_edit_account_nickname_input");
	public static final By IBAN=By.id("com.alrajhicapital:id/add_edit_account_iban_no_input");
	public static final By AccountHolderName=By.id("com.alrajhicapital:id/add_edit_account_account_holder_name_input");
	public static final By cardAliasName=By.id("com.alrajhicapital:id/add_card_alias_input");
	public static final By cardCVV=By.id("com.alrajhicapital:id/add_card_cvv_input");
	public static final By cardPrefCheckBox=By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
	public static final By submitBTN=By.id("com.alrajhicapital:id/first_button");	
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='ARB']");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	
	
    public void AddAccount() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(AddAccount);
			ReportManager.LogResult("micPass","Click on Add New Account","Add New Account Clicked");
			driver.element().click(AccountHolderNickname).type(AccountHolderNickname, "ARB");
			Thread.sleep(2000);
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Account Holder Nickname","Account Holder Nickname Entered as ARB");
			//driver.element().click(IBAN).type(IBAN, "SA90 8000 0204 6080 1523 7971");
			//driver.element().click(IBAN).typeAppend(IBAN,"SA20 8000 0204 6080 1523 9910");
			driver.element().click(IBAN).typeAppend(IBAN,"SA90 8000 0204 6080 1522 6040");
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter IBAN","IBAN Entered Successfully");		
			
			Boolean btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (!btnStatus) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Disabled");
			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Enabled");
			}
			driver.element().click(AccountHolderName).type(AccountHolderName, "VIJAYAKANTH KUMAR MEERA DEVAGI");
			//driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Account Holder Name","Account Holder Name Entered as ARB");
			driver.element().click(cardPrefCheckBox);
			ReportManager.LogResult("micPass","Click on This is my default card","This is my default card Checkbox Clicked");
			driver.element().touch().hideNativeKeyboard();
			btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (btnStatus) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Enabled");
			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Disabled");
			}
			
			driver.element().click(submitBTN);
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked");
//			Thread.sleep(30000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"UCM")).perform();
		    driver.element().click(doneBTN);
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if ARB Account has been added or Not", "ARB Account Added Successfully");			
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				//driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if ARB Account has been added or Not", "Error on Adding ARB Account");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
