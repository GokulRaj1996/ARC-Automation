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

public class UCM_6547_AddCard {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UCM_6547_AddCard(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	public static final By Accounts_Cards=By.xpath("//android.widget.TextView[@text='Accounts & Cards']");
	public static final By AddCard=By.xpath("//android.widget.TextView[@text='Add New Card']");
	public static final By cardHoldername=By.id("com.alrajhicapital:id/add_card_holder_name_input");
	public static final By cardNumber=By.id("com.alrajhicapital:id/add_card_card_number_input");
	public static final By cardEXPDate=By.id("com.alrajhicapital:id/add_card_expiry_date_input");
	public static final By cardAliasName=By.id("com.alrajhicapital:id/add_card_alias_input");
	public static final By cardCVV=By.id("com.alrajhicapital:id/add_card_cvv_input");
	public static final By cardPrefCheckBox=By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
	public static final By submitBTN=By.id("com.alrajhicapital:id/submit_button");	
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Your Master Card has been added successfully']");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");

	
	
    public void AddCard() {
    	
    	try {
        		
    		ReportManager = new ReportManager(driver);
    		
			driver.element().click(TotalCash);
			ReportManager.LogResult("micPass","Click on TotalCash Button","TotalCash Button Clicked");
			driver.element().click(Accounts_Cards);
			ReportManager.LogResult("micPass","Click on Accounts Cards Button","Accounts Cards Button Clicked");
			driver.element().click(AddCard);
			ReportManager.LogResult("micPass","Click on Add New Card","Add New Card Clicked");			
			driver.element().click(cardHoldername).type(cardHoldername, "Master");
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Card Holder Name","Card Holder Name Entered as ARB");
			driver.element().click(cardNumber).type(cardNumber, "5105 1051 0510 5100");
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Card Number","Card Number Entered Successfully");
			driver.element().click(cardEXPDate);
			driver.element().type(cardEXPDate, "12/24");
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Card Expiry Date","Expiry Date Entered Successfully");
			driver.element().click(cardAliasName).type(cardAliasName, "Master");
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Card Alias Name","Card Alias Name Entered as ARB");
			Boolean btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (!btnStatus) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Disabled");
			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Enabled");
			}
			driver.element().click(cardCVV).type(cardCVV, "123");
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter Card CVV","CVV Entered Successfully");
			driver.element().click(cardPrefCheckBox);
			ReportManager.LogResult("micPass","Click on This is my default card","This is my default card Checkbox Clicked");
			btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (btnStatus) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Enabled");
			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable after entering all the Mandatory Fields","Submit Button is Disabled");
			}
			
			driver.element().click(submitBTN);
			ReportManager.LogResult("micPass","Click on Save Button","Save Button Clicked");
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Master Card has been added or Not", "Master Card Added Successfully");						
				driver.element().click(doneBTN);
				driver.element().click(backBTN);
				driver.element().click(backBTN);
				//driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if Master Card has been added or Not", "Error on Adding Card");	
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
