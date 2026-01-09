package Pages.Superapp.IOS;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;

public class Smoke_LB_VerifyBuyOrder {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public Smoke_LB_VerifyBuyOrder(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By discoverMenu= AppiumBy.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By gotitBTN= AppiumBy.id("com.alrajhicapital:id/Got_it");
    public static final By exploreStock= AppiumBy.id("com.alrajhicapital:id/sm_explore_market");
    public static final By skipBTN= AppiumBy.id("com.alrajhicapital:id/skip");
    public static final By selectStock= AppiumBy.id("com.alrajhicapital:id/stock_row_press2");
    //public static final By buyBTN_Popup= AppiumBy.accessibilityId("com.alrajhicapital:id/overview_action_1");
    public static final By buyBTN= AppiumBy.id("com.alrajhicapital:id/overview_action_1");
    public static final By stockQTY= AppiumBy.id("com.alrajhicapital:id/trade_pad_quantity_input");
    public static final By placeOrder= AppiumBy.id("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By confirmBTN= AppiumBy.id("com.alrajhicapital:id/send_normal_order_confirm_button");
    public static final By successMessage=By.xpath("//android.widget.TextView[@text=\"Order successfully placed\"]");
    public static final By viewActiveOrder= AppiumBy.id("com.alrajhicapital:id/view_active_orders_button");
    public static final By backBTN= AppiumBy.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By HomeBtn= AppiumBy.id("com.alrajhicapital:id/homepage_tab_0");
    
    public void SMVerifyBuyOrder() {
    	
    	try {
    		
    		ReportManager = new ReportManager(driver);
    		driver.element().click(discoverMenu);
			ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully");
			ReportManager.clickGotit();
			ReportManager.LogResult("micPass","Click on Settings Link","Settings Link Clicked Sucessfully");			
			driver.element().click(exploreStock);
			ReportManager.LogResult("micPass","Click on Explore Stock","Explore Stock Link Clicked Sucessfully");
			ReportManager.clickSkip();
			ReportManager.LogResult("micPass","Click on Skip button","Skip button Clicked Sucessfully");
			driver.element().click(selectStock);
			ReportManager.LogResult("micPass","Select the Stock to Perform Buy Order","Stock Selected Successfully");
			driver.element().click(buyBTN);
			ReportManager.LogResult("micPass","Click on Buy Button","Buy Button Clicked Successfully");
			driver.element().click(stockQTY);
			Thread.sleep(10000);
			driver.element().typeAppend(stockQTY, "15");
			ReportManager.LogResult("micPass","Enter the Buy Qty","Buy Qty Entered Successfully");
			driver.element().touch().hideNativeKeyboard();
			utils.getStockPrice(driver);
			driver.element().click(placeOrder);
			ReportManager.LogResult("micPass","Click on Place Order Buy Button","Place Order Buy Button Clicked Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(viewActiveOrder);
				ReportManager.clickSkip();
				//driver.element().waitToBeReady(skipBTN).click(skipBTN);
				ReportManager.LogResult("micPass","Click on Skip button","Skip button Clicked Sucessfully");
				driver.element().click(backBTN);				
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on Place Order in SM");
			}	
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Edit Personal Info","Error on Edit Personal Info: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
