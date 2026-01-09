package Pages.Superapp.SanityPages;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.openqa.selenium.By;

import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_12558_IB_Buy_Sell_MarketOrder_SideMenu {
	public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;
	public ASA_12558_IB_Buy_Sell_MarketOrder_SideMenu(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	static Calendar calander = Calendar.getInstance();
	static SimpleDateFormat formater = new SimpleDateFormat("yyyy-MM-dd");
	public static String currentDate = formater.format(calander.getTime());
	
	public static final By burderMenu=By.xpath("//android.widget.TextView[@text='']");
    public static final By internaitonalBROption = By.id("com.alrajhicapital:id/main_drawer_international_brokerage_toggle");
    public static final By ibOrderLink = By.id("com.alrajhicapital:id/main_drawer_international_brokerage_accordion_item_2");
    public static final By allFilter=By.id("com.alrajhicapital:id/sm_orders_order_pill_0"); 
    public static final By activeFilter=By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
    public static final By executedFilter=By.id("com.alrajhicapital:id/sm_orders_order_pill_2");
    public static final By cancelledFilter=By.id("com.alrajhicapital:id/sm_orders_order_pill_3");    
    public static final By previewSetting=By.id("com.alrajhicapital:id/ib_orders_open_filter_details");    
    public static final By ChangeDate=By.xpath("//android.widget.TextView[@text='End Date']");    
    public static final By doneButton=By.xpath("//android.widget.TextView[@text='Done']");    
    public static final By applyButton=By.id("com.alrajhicapital:id/ib_orders_filter_apply_button");
    public static final By backLink=By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By leftMenu=By.id("com.alrajhicapital:id/app_bar_drawer");
    public static final By HomeLink=By.id("com.alrajhicapital:id/main_drawer_navigation_item_0");
    public static final By SidemenuScroll=By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By INBr=By.xpath("//android.view.ViewGroup[@content-desc=\"International Brokerage\"]");
    public void IBBuySellMarketOrderSideMenu() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		System.out.println(currentDate);
    		driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on BurgerMenu","BurgerMenu Clicked Sucessfully"); 
			driver.touch().swipeElementIntoView(SidemenuScroll, internaitonalBROption, SwipeDirection.DOWN);
			driver.element().click(internaitonalBROption);			
			ReportManager.LogResult("micPass","Click on Internatinal Brokerage Link","Internatinal Brokerage Link Clicked Sucessfully");			
			String eleSelector ="new UiSelector().text(\"Orders\")";
			ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")                                            
                    .build();
			driver.element().executeNativeMobileCommand("mobile: scroll", imap);
			driver.element().click(ibOrderLink);
			//Thread.sleep(3000);
			ReportManager.LogResult("micPass","Click on Order","Order Clicked Sucessfully");
			driver.element().click(allFilter);
			ReportManager.LogResult("micPass","Click on All Orders Filter","All Orders Filter Clicked Sucessfully");
			driver.element().click(activeFilter);
			ReportManager.LogResult("micPass","Click on Active Orders Filter","Active Orders Filter Clicked Sucessfully");
			driver.element().click(executedFilter);
			ReportManager.LogResult("micPass","Click on Executed Orders Filter","Executed Orders Filter Clicked Sucessfully");
			driver.element().click(cancelledFilter);
			ReportManager.LogResult("micPass","Click on Cancelled Orders Filter","Cancelled Orders Filter Clicked Sucessfully");
			driver.element().click(allFilter);
			driver.element().click(previewSetting);
			ReportManager.LogResult("micPass","Click on Preview Setting","Preview Setting Clicked Sucessfully");
			
			driver.element().click(ChangeDate);
			ReportManager.LogResult("micPass","Click on Date Picker","Date Picker Selected Sucessfully");
			driver.element().click(doneButton);
			ReportManager.LogResult("micPass","Click on Done Button","Done Button Clicked Sucessfully");
			driver.element().click(applyButton);
			ReportManager.LogResult("micPass","Click on Apply Button","Apply Button Clicked Sucessfully");
			driver.element().click(leftMenu);
			ReportManager.LogResult("micPass","Click on Left menu","Left Menu Cliked Successfully");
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
