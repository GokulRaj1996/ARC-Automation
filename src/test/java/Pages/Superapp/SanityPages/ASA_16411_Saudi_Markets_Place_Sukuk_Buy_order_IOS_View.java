package Pages.Superapp.SanityPages;
import Helper.utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;


public class ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_16411_Saudi_Markets_Place_Sukuk_Buy_order_IOS_View(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
	}
	public static final By discover_icon=AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");//new element
	public static final By got_it=AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
	public static final By stock_text_under_saudi_markt=AppiumBy.accessibilityId("com.alrajhicapital:id/sm_explore_market");
	public static final By search_field=AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
	public static final By stock_after_search=AppiumBy.accessibilityId("com.alrajhicapital:id/stock_row_press1");
	public static final By buy_tab=AppiumBy.accessibilityId("com.alrajhicapital:id/overview_action_1");
	public static final By amount_field_sukuk=By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/trade_pad_quantity_input\"]");
	public static final By limit_price=By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/trade_pad_price_input\"]");
	public static final By Buy_order=AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_place_order_button");
    public static final By confirm_button=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/send_normal_order_confirm_button\"]");
	public static final By filter=AppiumBy.accessibilityId("com.alrajhicapital:id/filter_search_pill_0");
	public static final By click_anywhere=By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[39]");
	private static final By skipBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
	private final By viewActiveOrdersBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/view_active_orders_button");
	private final By notNowBtn = AppiumBy.accessibilityId("Not Now");
	private final By backspace = AppiumBy.accessibilityId("delete");
			
	public void place_sukuk()
	{
		try
		{
			ReportManager=new ReportManager(driver);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micpass", "discover_icon", "discover_icon is clicked");
			ReportManager.clickGotit();
			driver.element().click(stock_text_under_saudi_markt);
			ReportManager.LogResult("micPass","Stock ", "Stock under Saudi market is clicked");
			ReportManager.clickSkip();
		   // Thread.sleep(5000);
			utils.waitForElementToPresent(driver,search_field,5);
		    driver.element().click(search_field);
		    driver.element().click(backspace);
		    driver.element().click(backspace);
		    driver.element().click(backspace);
		    driver.element().click(backspace);
			driver.element().click(search_field).typeAppend(search_field,"5252");
			ReportManager.LogResult("micPass","Search Field", "Stock is typed");
//			Thread.sleep(5000);
			driver.element().click(click_anywhere);
			//Thread.sleep(2000);
			//driver.element().click(filter);
//			driver.element().doubleClick(stock_after_search);
			utils.waitForElementToPresent(driver,stock_after_search,5);
			driver.touch().tap(stock_after_search).tap(stock_after_search);
			ReportManager.LogResult("micPass","Stock after search  ", "Stock after search is clicked");
			//Thread.sleep(3000);
			utils.waitForElementToPresent(driver,buy_tab,5);
			driver.element().click(buy_tab);
			ReportManager.LogResult("micPass","Buy tab ", "Buy Tab is clicked");
		//	Thread.sleep(2000);
			//driver.element().click(click_anywhere);
			utils.waitForElementToPresent(driver,amount_field_sukuk,5);
			driver.element().verifyThat(amount_field_sukuk).exists().perform();
			driver.element().click(amount_field_sukuk).typeAppend(amount_field_sukuk,"1000");
	    	ReportManager.LogResult("micPass","Amount Field ", "Amount is typed");
//			
			driver.element().click(click_anywhere);
		 //   Thread.sleep(3000);
//
			utils.waitForElementToPresent(driver,limit_price,5);
		   driver.element().click(limit_price).typeAppend(limit_price, "150");
		  // 	Thread.sleep(2000);
     		//driver.element().type(limit_price,"100");
//			
     		ReportManager.LogResult("micPass","Limit Price ", "Limit Price is typed");
//			
     		driver.element().click(click_anywhere);
					//Thread.sleep(2000);
//			driver.element().click(place_order);
			utils.waitForElementToPresent(driver,Buy_order,5);
     		driver.element().click(Buy_order);
			ReportManager.LogResult("micPass","Buy Order Button", "Buy order button is clicked");
			driver.element().click(confirm_button);
			ReportManager.LogResult("micPass","Confirm Button", "Confirm Button is clicked");
     		driver.element().verifyThat(notNowBtn).exists().perform();
			driver.touch().tap(notNowBtn);
			driver.element().verifyThat(viewActiveOrdersBtn).exists().perform();
			driver.touch().tap(viewActiveOrdersBtn);
			BaseTest.executionStatus="Success";
		}
		catch (Exception e) 
		{
			ReportManager.LogResult("micFail", "Place Sukuk Order", "errror in Place sukuk order /n" + e.getMessage());
			e.printStackTrace();
			
		
		}
		
		
	}

	}


