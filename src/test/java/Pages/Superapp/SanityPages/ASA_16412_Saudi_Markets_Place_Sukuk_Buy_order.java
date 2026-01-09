package Pages.Superapp.SanityPages;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;


public class ASA_16412_Saudi_Markets_Place_Sukuk_Buy_order {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_16412_Saudi_Markets_Place_Sukuk_Buy_order(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
	}
	public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By Explore_stock_text_under_saudi_markt=By.id("com.alrajhicapital:id/sm_explore_market");
	public static final By skip_button=By.id("com.alrajhicapital:id/skip");
	public static final By search_field=By.id("com.alrajhicapital:id/saudi_search_bar_input");
	public static final By stock_after_search=By.id("com.alrajhicapital:id/stock_row_press1");
	public static final By buy_tab=By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='Buy']");
	public static final By amount_field_sukuk=By.xpath("//android.widget.EditText[@resource-id='com.alrajhicapital:id/trade_pad_quantity_input']");
	public static final By limit_price=By.xpath("//android.widget.EditText[@content-desc='com.alrajhicapital:id/trade_pad_price_input']");
	public static final By Buy_order=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/trade_pad_place_order_button']");
	public static final By confirm_button=By.id("com.alrajhicapital:id/send_normal_order_confirm_button");
	public static final By filter=By.id("com.alrajhicapital:id/filter_search_pill_0");
	public static final By click_anywhere=By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"Notional Amount \"]");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Order successfully placed']");			
	public static final By btnOK=By.xpath("//android.widget.TextView[@text='Ok']");
	public void place_sukuk()
	{
		try
		{
			ReportManager=new ReportManager(driver);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micpass", "Discover_icon", "discover_icon is clicked");
			ReportManager.clickGotit();
			driver.element().touch().swipeElementIntoView("Saudi Market");
			//			driver.element().click(burgerMenu);
//			ReportManager.LogResult("micpass", "Burger icon", "Burger icon is clicked");
//			Thread.sleep(3000);
//			driver.element().click(saudi_market);
//			ReportManager.LogResult("micpass","Saudi Market", "Saudi Market is Clicked");
		//	driver.element().isElementDisplayed(trade_under_saudi);
			//driver.element().click(trade_under_saudi);
			driver.element().click(Explore_stock_text_under_saudi_markt);
			ReportManager.LogResult("micPass","Stock ", "Stock under Saudi market is clicked");
//     		driver.element().click(sukuk_tab);
////			ReportManager.LogResult("micpass","Sukuk_tab ", "Sukuk Tab is clicked");
		    Thread.sleep(5000);
		    
		    ReportManager.clickSkip();
		    Thread.sleep(5000);
			driver.element().click(search_field).typeAppend(search_field,"5252");
			ReportManager.LogResult("micPass","Search Field", "Stock is typed");
//			Thread.sleep(5000);
			driver.element().touch().hideNativeKeyboard();			
			Thread.sleep(2000);
			//driver.element().click(filter);
			driver.element().click(stock_after_search);
			ReportManager.LogResult("micPass","Stock after search  ", "Stock after search is clicked");
			Thread.sleep(5000);
			driver.element().click(buy_tab);
			ReportManager.LogResult("micPass","Buy tab ", "Buy Tab is clicked");
//			Thread.sleep(5000);
			//driver.element().click(click_anywhere);
			driver.element().click(amount_field_sukuk).typeAppend(amount_field_sukuk, "1000");
			driver.element().touch().hideNativeKeyboard();
	    	ReportManager.LogResult("micPass","Amount Field", "Amount is typed");
//			
//			driver.element().click(click_anywhere);

			driver.element().click(limit_price).clear(limit_price);
		    driver.element().click(limit_price).typeAppend(limit_price, "150");
		    ReportManager.LogResult("micPass","Limit Price", "Limit Price is typed");	  
		    driver.element().touch().hideNativeKeyboard();
			Thread.sleep(4000);
     		driver.element().click(Buy_order);
			ReportManager.LogResult("micPass","Buy Order Button", "Buy order button is clicked");
			driver.element().click(confirm_button);
			ReportManager.LogResult("micPass","Confirm Button", "Confirm Button is clicked");
			Thread.sleep(5000);
			Boolean elementStatus=null;
			try {
				elementStatus=driver.getDriver().findElement(successMessage).isDisplayed();
			} catch (Exception e) {
				// TODO: handle exception
				elementStatus=false;
			}
			System.out.println(elementStatus);
			if (elementStatus) {
				ReportManager.LogResult("micPass","Check if Order Placed?","Order Placed Successfully");
				ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}else {
				driver.element().click(btnOK);
				ReportManager.LogResult("micFail","Check if Order Placed?","Error on Placing Order");
				ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}		
			
		}
		catch (Exception e) 
		{
			ReportManager.LogResult("micFail", "Place Sukuk Order", "errror in Place sukuk order /n" + e.getMessage());
			e.printStackTrace();
			
		
		}
		
		
	}

	}


