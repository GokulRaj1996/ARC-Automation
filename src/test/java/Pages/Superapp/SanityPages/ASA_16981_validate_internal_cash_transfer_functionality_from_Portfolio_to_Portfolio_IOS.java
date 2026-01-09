package Pages.Superapp.SanityPages;


import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16981_validate_internal_cash_transfer_functionality_from_Portfolio_to_Portfolio_IOS {

	public SHAFT.GUI.WebDriver driver;
	 ReportManager ReportManager;
	
	
	
		public ASA_16981_validate_internal_cash_transfer_functionality_from_Portfolio_to_Portfolio_IOS (SHAFT.GUI.WebDriver driver) {
			this.driver = driver;
		}
		
		public static final By discover_icon=By.xpath("//android.widget.TextView[@text=\"Discover\"]");//new element
		public static final By got_it= AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
	    public static final By my_portfolio=AppiumBy.accessibilityId("com.alrajhicapital:id/sm_my_portfolios");
	    public static final By click_on_portfolio=AppiumBy.accessibilityId("com.alrajhicapital:id/home_sm_portfolio_card_0");
	    public static final By add_cash_button=AppiumBy.accessibilityId("com.alrajhicapital:id/add_cash_button");
	    public static final By from_field=AppiumBy.accessibilityId("com.alrajhicapital:id/from_input");
	    public static final By from_field_value=By.xpath("//android.widget.TextView[@text=\"Alrajhi capital account\"]");
	   
	    
	    public static final By alrahji_capital_account=AppiumBy.accessibilityId("com.alrajhicapital:id/item_0");
	    
		public static final By amount_field=AppiumBy.accessibilityId("com.alrajhicapital:id/amount_input");
	    
		public static final By click_any_where=AppiumBy.accessibilityId("//android.widget.TextView[@text=\"Enter your amount\"]");
		
		
		public static final By transfer_button =AppiumBy.accessibilityId("com.alrajhicapital:id/transfer");
		
		public static final By confirm=AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
		
		public static final By done=AppiumBy.accessibilityId("com.alrajhicapital:id/transfer");

	    public void validate_cash_functionality() {
	    	
	    	try {
	    		ReportManager=new ReportManager(driver);
	    		driver.element().click(discover_icon);
				ReportManager.LogResult("micPass","Discover icon","Discover icon Clicked Sucessfully");
				Report.ReportManager.clickGotit();
				driver.element().click(my_portfolio);
				ReportManager.LogResult("micPass","My portfolio","My portfolio is Clicked Sucessfully");  
				driver.element().click(click_on_portfolio);
				ReportManager.LogResult("micPass","Portfolio","Portfolio is Selected");
				driver.element().click(add_cash_button);
				ReportManager.LogResult("micPass","Add cash Button","Add cash Button is clicked");
				
				driver.element().click(from_field);
				ReportManager.LogResult("micPass","From","From  is clicked");
				
				driver.element().click(from_field_value);
				ReportManager.LogResult("micPass","From Value","From value is selected");
				
				
				driver.element().click(alrahji_capital_account);
				ReportManager.LogResult("micPass","Alrajhi capital account","Alrajhi capital account is selected");
				
				
				driver.element().click(amount_field);
				ReportManager.LogResult("micPass","amount field","Amount is typed");
				
				
				driver.element().click(click_any_where);
				
				driver.element().click(transfer_button);
				ReportManager.LogResult("micPass","transfer button","Transfer Button is clicked");
				
				driver.element().click(confirm);
				ReportManager.LogResult("micPass","confirm Button","Confirm Button is clicked");
				
				driver.element().click(done);
				ReportManager.LogResult("micPass","Done button","Done button is clicked");
				BaseTest.executionStatus="Success";
			} catch (Exception e) {
				ReportManager.LogResult("micFail","Verify Verify Tradeable Rights","Error on Verify Verify Tradeable Rights: /n"+e.getMessage());
				e.printStackTrace();
			}
	    	  
	    }
	}



