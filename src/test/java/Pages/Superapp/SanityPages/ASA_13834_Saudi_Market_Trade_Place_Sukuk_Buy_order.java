package Pages.Superapp.SanityPages;
import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;


public class ASA_13834_Saudi_Market_Trade_Place_Sukuk_Buy_order {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_13834_Saudi_Market_Trade_Place_Sukuk_Buy_order(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
	}
	public static final By discover_icon=By.xpath("//android.widget.TextView[@text=\"Discover\"]");//new element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By burgerMenu = By.xpath("//android.widget.TextView[@text='']");
	public static final By saudi_market=By.xpath("(//android.widget.TextView[@text=\"Saudi Market\"])[2]");
	//public static final By trade_under_saudi=By.xpath("//android.widget.TextView[@text=\"Trade\"]");
	//public static final By stock_text_under_saudi_markt=By.xpath("//android.widget.TextView[@text=\"Explore Stocks\"]");
	public static final By stock_text_under_saudi_markt=By.id("com.alrajhicapital:id/sm_explore_market");
	//public static final By sukuk_tab=By.xpath("//android.widget.TextView[@text=\"SUKUK\"]");
	public static final By search_field=By.id("com.alrajhicapital:id/saudi_search_bar_input");
	public static final By stock_after_search=By.id("com.alrajhicapital:id/swiper_swipeable_item_0");
	public static final By buy_tab=By.id("com.alrajhicapital:id/stock_detail_buy_stock_button");
	
	//android.widget.TextView[@text="Buy"]
//	public static final By amount_field_sukuk=By.xpath("//android.widget.EditText[@text=\"0\"]");
//	public static final By limit_price=By.id("com.alrajhicapital:id/trade_pad_price_input");
//	public static final By place_order=By.xpath("//android.widget.TextView[@text=\"Place Order\"]");
//	public static final By confirm_button=By.xpath("//android.widget.TextView[@text=\"Confirm\"]");	
	public static final By filter=By.id("com.alrajhicapital:id/filter_search_pill_0");
//	public static final By click_anywhere=By.xpath("//android.widget.TextView[@text=\"TASI\"]");
					
			
			
			
	public void place_sukuk()
	{
		try
		{
			ReportManager=new ReportManager(driver);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micpass", "discover_icon", "discover_icon is clicked");
			ReportManager.clickGotit();
			driver.element().click(stock_text_under_saudi_markt);
			Report.ReportManager.clickSkip();
			ReportManager.LogResult("micpass","Stock ", "Stock under Saudi market is clicked");
			driver.element().click(search_field).typeAppend(search_field,"5252");
			ReportManager.LogResult("micpass","Search Field", "Stock is typed");
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,filter,5);
			driver.element().click(filter);
			driver.element().click(stock_after_search);
			ReportManager.LogResult("micpass","Stock after search  ", "Stock after search is clicked");
			//Thread.sleep(3000);
		utils.waitForElementToPresent(driver,buy_tab,5);
			driver.element().click(buy_tab);
			ReportManager.LogResult("micpass","Buy tab ", "Buy Tab is clicked");
			
	}
		catch (Exception e) 
		{
			ReportManager.LogResult("micFail", "Place Sukuk Order", "errror in Place sukuk order /n" + e.getMessage());
			e.printStackTrace();
			
		
		}
		
		
	}

	}


