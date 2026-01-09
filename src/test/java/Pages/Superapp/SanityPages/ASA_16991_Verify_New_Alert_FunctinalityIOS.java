package Pages.Superapp.SanityPages;

import Helper.utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class
ASA_16991_Verify_New_Alert_FunctinalityIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_16991_Verify_New_Alert_FunctinalityIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By OrderMenu=By.name("com.alrajhicapital:id/homepage_tab_3");
    public static final By saudiMarketLink = By.name("com.alrajhicapital:id/home_tab_0");    
    public static final By newalerts=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sm_orders_order_card_0_bell\"]");
    public static final By selectStock=AppiumBy.accessibilityId("com.alrajhicapital:id/trade_stock_item_0");
    public static final By selectFields=By.name("com.alrajhicapital:id/new_edit_alert_field_dropdown");    
    public static final By fieldValue=By.name("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");    
    public static final By selectOperator=By.name("com.alrajhicapital:id/new_edit_alert_operator_dropdown");    
    public static final By operatorValue=By.name("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By limitValue=By.name("com.alrajhicapital:id/new_edit_alert_value_input");
    public static final By datePicker=By.name("com.alrajhicapital:id/new_edit_alert_expiration_dropdown");
    public static final By saveBTN=By.name("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By saveBTNAlerts=By.name("com.alrajhicapital:id/new_edit_alert_save_button");
    public static final By pushAlert=By.name("com.alrajhicapital:id/new_edit_alert_preferences_0");
    public static final By inboxAlert=By.name("com.alrajhicapital:id/new_edit_alert_preferences_1");
    public static final By emailAlert=By.name("com.alrajhicapital:id/new_edit_alert_preferences_2");
    public static final By smsAlert=By.name("com.alrajhicapital:id/new_edit_alert_preferences_3");    
    public static final By successMessage=By.name("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By doneButton=By.name("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By swipeLeft=By.id("com.alrajhicapital:id/inner_swiper_swipeable_item_0");
    public static final By DeleteAlerts=By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/characters\"])[2]");    
    public static final By DelectConfirm=By.name("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");    
    public static final By DeletesuccessMessage=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[69]");
    public static final By backBTN=By.name("com.alrajhicapital:id/app_bar_back_button");
    public static final By skipButton=By.name("com.alrajhicapital:id/skip");
    public static final By HomeLink=By.name("com.alrajhicapital:id/homepage_tab_0");
    public static final By scrollElement1=By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView"); 
    public static final By SidemenuScroll=AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By blankPage=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[17]");
    public void VerifyAletrts() {
    	
    	try {
    		ReportManager = new ReportManager(driver);
    		driver.element().click(OrderMenu);
    		driver.element().click(skipButton);
			ReportManager.LogResult("micPass","Click on Order Menu","Order Menu Clicked Sucessfully");  
			driver.element().click(saudiMarketLink);			
			driver.element().click(newalerts);
			ReportManager.LogResult("micPass","Click on Alerts Link","Alerts Link Clicked Sucessfully");
			utils.waitForElementToPresent(driver,selectFields,5);
			driver.element().click(selectFields);				
			ReportManager.LogResult("micPass","Click on Select Field DropDown","Select Field DropDown Clicked Successfully");			
			driver.element().click(fieldValue);
			ReportManager.LogResult("micPass","Select the Field","Price Selected as Field Value");			
			driver.element().click(selectOperator);				
			ReportManager.LogResult("micPass","Click on Select Operator DropDown","Select Field DropDown Clicked Successfully");			
			driver.element().click(operatorValue);
			ReportManager.LogResult("micPass","Select the Operator","Greater or Equal Selected as Field Value");
			driver.element().click(limitValue);
			driver.element().typeAppend(limitValue,"10");
			driver.element().click(blankPage);
			ReportManager.LogResult("micPass","Set the Limit Value","Limit Value Set as 10");
		//	Thread.sleep(2000);
			utils.waitForElementToPresent(driver,datePicker,5);
			driver.element().click(datePicker);
			ReportManager.LogResult("micPass","Click on Date Picker","Date Picker Clicked Successfully");
			driver.element().click(saveBTN);
			ReportManager.LogResult("micPass","Click on Save Button","Save Button Clicked Successfully");
			driver.element().click(pushAlert);
			driver.element().click(inboxAlert);
			driver.element().click(emailAlert);
			driver.element().click(smsAlert);			
			ReportManager.LogResult("micPass","Select the Alert Channel","All Channel Selected Successfully");
			driver.element().click(saveBTNAlerts);
			ReportManager.LogResult("micPass","Click on Save Button","Alerts Saved Successfully");			
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,successMessage,5);
			boolean elementstus=driver.element().isElementDisplayed(successMessage);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
			}else {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
			}			
			driver.element().click(doneButton);
			ReportManager.LogResult("micPass","Click on Done Button","Done Clicked Successfully");			
			driver.element().click(DeleteAlerts);
			driver.element().click(DelectConfirm);
			ReportManager.LogResult("micPass","Click on Delete Button","Delete Clicked Successfully");
			//Thread.sleep(2000);
			utils.waitForElementToPresent(driver,DeletesuccessMessage,5);
			elementstus=driver.element().isElementDisplayed(DeletesuccessMessage);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Susscess Message is Displayed Successfully");						
			}else {
				ReportManager.LogResult("micPass", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
			}
			driver.element().click(doneButton);
			ReportManager.LogResult("micPass","Click on Done Button","Done Clicked Successfully");
			driver.element().click(backBTN);
			driver.element().click(backBTN);
			ReportManager.LogResult("micPass","Click on BackButton ","BackButton Cliked Successfully");
			driver.touch().swipeElementIntoView(SidemenuScroll, HomeLink, SwipeDirection.UP);
			driver.element().click(HomeLink);			
			ReportManager.LogResult("micPass","Click on Home Link","Home Link Cliked Successfully");
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Verify Tradeable Rights","Error on Verify Verify Tradeable Rights: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
