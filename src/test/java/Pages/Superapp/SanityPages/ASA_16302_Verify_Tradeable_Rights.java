package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16302_Verify_Tradeable_Rights {
	public SHAFT.GUI.WebDriver driver;
	 ReportManager ReportManager;
	public ASA_16302_Verify_Tradeable_Rights(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By saudiMarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])[2]");
    public static final By tradeableRights=By.xpath("//android.widget.TextView[@text=\"Tradable Rights\"]");    
    //public static final By selectPortfolio=By.id("com.alrajhicapital:id/tradable_rights_main_screen_portfolio_name_2");
    public static By selectPortfolio=By.id("com.alrajhicapital:id/tradable_rights_main_screen_holding_0");

	public static final By portfolio1 = By.xpath("//android.widget.TextView[@text='01200122545']");
	public static final By subscribBTN=By.xpath("//android.widget.TextView[@text=\"Subscribe\"]");
    public static final By selectStock=By.id("com.alrajhicapital:id/tradable_rights_main_screen_holding_0");
    public static final By selectPortfolioListDD=By.id("com.alrajhicapital:id/tradable_rights_subscription_screen_select_portfolio_dropdown");
    public static final By selectPortfolioList=By.id("com.alrajhicapital:id/saudi_market_select_portfolio_option_0");
    public static final By qty=By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/tradable_rights_quantity_input\"]");    
    public static final By confitmBTN=By.id("com.alrajhicapital:id/btn_confirm");    
    public static final By successMessage=By.xpath("//android.widget.TextView[@text=\"Tradable Right Subscribed\"]");
    public static final By viewTradeableRightsBTN=By.id("com.alrajhicapital:id/view_tradabale_rights");
	public static final By tradeableRights1 = By.xpath("(//android.widget.TextView[@text='Tradable Rights'])[2]");
    public static final By backLink=By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By swipeLeft=By.id("com.alrajhicapital:id/tradable_rights_main_screen_holding_0"); 
    public static final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");
    public void VerifyTradeableRights() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		driver.element().click(burderMenu);
    		ReportManager.clickGotit();
			ReportManager.LogResult("micPass","Click on Discover","Discover Clicked Sucessfully");  
			String eleSelector ="new UiSelector().text(\"Tradable Rights\")";
			ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
                    .put("strategy", "-android uiautomator")
                    .put("selector", eleSelector)
                    .put("direction", "up")                                            
                    .build();
			driver.element().executeNativeMobileCommand("mobile: scroll", imap);
			driver.element().click(tradeableRights);
			ReportManager.LogResult("micPass","Click on Tradeable Rights","Tradeable Rights Clicked Sucessfully");
			driver.element().click(portfolio1);
			ReportManager.LogResult("micPass","Select Tradeable Portfolio","Tradeable Portfolio Selected Sucessfully");
					driver.element().click(tradeableRights1);
			driver.element().click(qty);
			driver.element().typeAppend(qty,"1");			
			driver.touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter the Subscription Quantity","Subscription Quantity  Entered as 1");
			driver.element().click(subscribBTN);
			ReportManager.LogResult("micPass","Click on Subscribe Button","Subscribe Button Clicked Sucessfully");
			driver.element().click(confitmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,viewTradeableRightsBTN,5);
			boolean elementstus=driver.element().isElementDisplayed(viewTradeableRightsBTN);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
				driver.element().click(viewTradeableRightsBTN);
				ReportManager.LogResult("micPass","Click on View Tradeable Rights Button","View Tradeable Rights Button Clicked Successfully");
				ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
			}
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Verify Tradeable Rights","Error on Verify Verify Tradeable Rights: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
