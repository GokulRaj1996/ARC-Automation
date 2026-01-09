package Pages.Regression.UCM.Android;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.github.dockerjava.api.model.Device;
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

public class AddCard {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public AddCard(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By TotalCash=By.id("com.alrajhicapital:id/cash_value");
	//public static final By Accounts_Cards=By.xpath("//android.widget.TextView[@text='Accounts & Cards']");
	public static final By Accounts_Cards=By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
	//public static final By AddCard=By.xpath("//android.widget.TextView[@text='Add New Card']");
	public static final By AddCard=By.id("com.alrajhicapital:id/add_new_card_press_text");
	public static final By cardHoldername=By.id("com.alrajhicapital:id/add_card_holder_name_input");
	public static final By cardNumber=By.id("com.alrajhicapital:id/add_card_card_number_input");
	public static final By cardEXPDate=By.id("com.alrajhicapital:id/add_card_expiry_date_input");
	public static final By cardAliasName=By.id("com.alrajhicapital:id/add_card_alias_input");
	public static final By cardCVV=By.id("com.alrajhicapital:id/add_card_cvv_input");
	public static final By cardPrefCheckBox=By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
	public static final By submitBTN=By.id("com.alrajhicapital:id/submit_button");
	public static final By successMessage=By.name("com.alrajhicapital:id/card_item_delete_0");
	public static final By doneBTN=By.xpath("//android.widget.TextView[@text='Done']");
	public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By hideKeyBoard=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[2]");

	  private By successMessage(String CardType) {
	        return By.xpath("//android.widget.TextView[@text='Your "+CardType+" Card has been added successfully']");
	    }
	
	  public void hideKeyBoard() {
		  if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().touch().hideNativeKeyboard();
			}else {
				driver.element().click(hideKeyBoard);
			}
	  }
    public void AddCard(String CardType) {
    	
    	try {
        		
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
			driver.element().click(AddCard);
			ReportManager.LogResult("micPass","Click on Add New Card","Add New Card Clicked");			
			driver.element().click(cardHoldername).typeAppend(cardHoldername, CardType);
			ReportManager.LogResult("micPass","Enter Card Holder Name","Card Holder Name Entered as "+CardType);
			hideKeyBoard();
			
			
			switch (CardType) {
			case "Master": {
				driver.element().click(cardNumber).typeAppend(cardNumber, "5105");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "1051");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "0510");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "5100");
				Thread.sleep(2000);
				hideKeyBoard();
				ReportManager.LogResult("micPass","Enter Card Number","Card Number Entered Successfully");
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "12/30");
				}else {
				driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "12");
				Thread.sleep(2000);
				driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "30");}
				hideKeyBoard();
				ReportManager.LogResult("micPass","Enter Card Expiry Date","Expiry Date Entered Successfully");
				break;
			}
			case "Visa":{
				driver.element().click(cardNumber).typeAppend(cardNumber, "4012");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "0010");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "3714");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "1112");
				Thread.sleep(2000);
				hideKeyBoard();
				ReportManager.LogResult("micPass","Enter Card Number","Card Number Entered Successfully");
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "12/30");
				}else {
				driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "12");
				Thread.sleep(2000);
				driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "30");}
				hideKeyBoard();
				ReportManager.LogResult("micPass","Enter Card Expiry Date","Expiry Date Entered Successfully");
				break;
			}
			case "Mada":{
				driver.element().click(cardNumber).typeAppend(cardNumber, "5358");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "2531");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "4220");
				Thread.sleep(2000);
				driver.element().click(cardNumber).typeAppend(cardNumber, "6665");
				Thread.sleep(2000);
				hideKeyBoard();
				ReportManager.LogResult("micPass","Enter Card Number","Card Number Entered Successfully");
				if (BaseTest.device.equalsIgnoreCase("Android")) {
					driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "12/30");
				}else {
				driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "12");
				Thread.sleep(2000);
				driver.element().click(cardEXPDate).typeAppend(cardEXPDate, "30");}
				hideKeyBoard();
				ReportManager.LogResult("micPass","Enter Card Expiry Date","Expiry Date Entered Successfully");
				break;
			}
			default:
				ReportManager.LogResult("micPass","Check the Card Name","InValid Card Name "+CardType);
			}
					
			driver.element().click(cardAliasName).typeAppend(cardAliasName, CardType);
			hideKeyBoard();
			ReportManager.LogResult("micPass","Enter Card Alias Name","Card Alias Name Entered as "+CardType);
			Boolean btnStatus= driver.getDriver().findElement(submitBTN).isEnabled();
			if (!btnStatus) {
				ReportManager.LogResult("micPass","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Disabled");
			}else {
				ReportManager.LogResult("micFail","Check if Submit Button is enable before entering all the Mandatory Fields","Submit Button is Enabled");
			}
			driver.element().click(cardCVV).typeAppend(cardCVV, "123");
			hideKeyBoard();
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
			Boolean elementstus=false;
			if (BaseTest.device.equalsIgnoreCase("Android")) {
				elementstus=driver.element().isElementDisplayed(successMessage(CardType));
			}else {
				Thread.sleep(10000);
				new TouchAction((PerformsTouchActions) driver.getDriver())	
	    		.tap(PointOption.point(209, 839)).perform();
				elementstus=driver.element().isElementDisplayed(successMessage);
			}
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if "+CardType+" Card has been added or Not", CardType+" Card Added Successfully");						
				if (BaseTest.device.equalsIgnoreCase("Android")) {
				driver.element().click(doneBTN);
				}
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
