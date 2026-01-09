package Pages.UPM.OldPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class Subscribe_Investment_Fund {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public Subscribe_Investment_Fund(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	public static final By investment_fund_Link = By.id("com.alrajhicapital:id/if_pill") ;
	public static final By subscribeButton = By.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/subscribe\"])[2]") ;
	public static final By startTrade = By.id("com.alrajhicapital:id/subscribe_start_trade") ;
	public static final By newportfolioName=By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/-\"]");
	public static final By currencyDropdown=By.xpath("//android.widget.EditText[@content-desc='undefined_dropdown']");
    public static final By nextBtn=By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/next\"]");
    public static final By gotohomeBtn=By.xpath("//android.widget.TextView[@text='Go to Home']");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By submitbtn = By.id("com.alrajhicapital:id/submit");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'Success')]");
    public static final By scroller=By.xpath("//android.widget.ScrollView");
    public static final By lookElement=By.id("com.alrajhicapital:id/home_markets_pill_0");
    public static final By scrollH=By.xpath("(//android.widget.HorizontalScrollView)[2]");
    public static final By scrollV=By.xpath("(//android.widget.ScrollView)[1]");
    public static final By internatinalMarket_Link = By.id("com.alrajhicapital:id/ib_pill") ;
	public void SubscribeInvestmentFund() {
    	
    	try {
    		ReportManager=new ReportManager(driver);    		
    		driver.element().touch().swipeElementIntoView(scrollH, investment_fund_Link, SwipeDirection.RIGHT);
    		driver.element().click(investment_fund_Link);
			ReportManager.LogResult("micPass","Click on Investment Fund Link","Investment Fund Link Clicked Successfully");
//			driver.touch().swipeElementIntoView(scroller, lookElement, SwipeDirection.DOWN);
			driver.element().touch().swipeElementIntoView("Live Market");
			driver.element().click(subscribeButton);
			ReportManager.LogResult("micPass","Click on Subscribe Button","Subscribe Button Clicked Successfully");			
			driver.element().click(startTrade);
			ReportManager.LogResult("micPass","Click on Subscribe & Start Trading Button","Subscribe & Start Trading Button Clicked Successfully");
			driver.element().click(newportfolioName);
			Thread.sleep(2000);
			driver.element().type(newportfolioName, "AutoPortfolioOne");
			ReportManager.LogResult("micPass","Enter New Portfolio Name","New Portfolio Name Entered as AutoPortfolioOne Change Saved Successfully");
			driver.element().touch().swipeElementIntoView("SAR"); //ScrollDown("SAR");
			String CurrName= driver.element().getText(currencyDropdown);
			System.out.println(CurrName);
			ReportManager.LogResult("micPass","Verify the Selected Currency","Currency "+CurrName+" Selected Successfully");
			driver.element().click(blankpage);
			driver.element().click(nextBtn);
			ReportManager.LogResult("micPass","Click on Next Button","Next Button Clicked Successfully");		
			driver.element().click(submitbtn);
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass","Check if Portfolio is Created or Not","New Portfolio Created Successfully");							
				driver.element().click(gotohomeBtn);
				driver.element().click(HomeBtn);
			}else {
				ReportManager.LogResult("micFail", "Check if Portfolio is Created or Not", "Error on Creating Portfolio");
			}	
			
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
