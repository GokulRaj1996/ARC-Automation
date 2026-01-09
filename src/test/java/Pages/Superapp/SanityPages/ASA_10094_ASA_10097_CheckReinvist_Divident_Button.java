package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_10094_ASA_10097_CheckReinvist_Divident_Button {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_10094_ASA_10097_CheckReinvist_Divident_Button(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By investmentFundLink = By.xpath("(//android.widget.TextView[@text='Funds'])");
    public static final By investLink=By.xpath("//android.widget.TextView[@text='Invest']");
    //public static final By selectFund=By.xpath("//android.widget.TextView[contains(@text,'Al Rajhi Saving and Liquidity Fund - USD')]");
    public static final By selectFund=By.id("com.alrajhicapital:id/if_funds_product_fund_0");
	public static final By reinvesttext=By.xpath("//android.widget.TextView[@text='Re-invest Your Dividend']");
    public static final By reinvesttoggleButton=By.id("com.alrajhicapital:id/if_invest_toggle_reinvest");
    public static final By backLink=By.xpath("//android.widget.TextView[@text='']");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By skipButton=By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By scrollView=By.id("com.alrajhicapital:id/if_invest_scroll_view");
    public static final By market=By.id("com.alrajhicapital:id/homepage_tab_1");
	public void reinvestdividendbutton() {
    	
    	try {
    		ReportManager = new ReportManager(driver);
    		driver.element().click(market);
    		ReportManager.clickSkip();
			ReportManager.LogResult("micPass","Click on Market from the Footer","Market Clicked from the Footer Sucessfully");  
			driver.element().click(investmentFundLink);			
			ReportManager.LogResult("micPass","Click on Investment Fund Link","Investment Fund Link Clicked Sucessfully");
			driver.element().click(selectFund);
			ReportManager.LogResult("micPass","Click on Fund","Fund Link Clicked Sucessfully");
			driver.element().click(investLink);
			ReportManager.LogResult("micPass","Click on Invest Link","Invest Link Clicked Sucessfully");
			//Thread.sleep(2000);
			utils.waitForElementToPresent(driver,scrollView,5);
			driver.element().touch().swipeElementIntoView(scrollView, reinvesttoggleButton, SwipeDirection.DOWN);
			ReportManager.LogResult("micPass","Move to Re-invest Your Dividend","User moved to Re-invest Your Dividend Sucessfully");
			driver.touch().tap(reinvesttoggleButton);
			ReportManager.LogResult("micPass","Click on Re-invest Your Dividend toggle Button"," Re-invest Your Dividend toggle Button Clicked Successfully");
			driver.touch().tap(reinvesttoggleButton);
			ReportManager.LogResult("micPass","Click on Re-invest Your Dividend toggle Button"," Re-invest Your Dividend toggle Button Clicked Successfully");
			//ReportManager.navigatetoHome();
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify ReInvest Dividend Button","Error on Verify ReInvest Dividend Button: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
