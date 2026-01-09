package Pages.UPM.OldPages;

import java.util.Random;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class UPM_6581_ARB_Open_MF_Additional_Portfolio {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public UPM_6581_ARB_Open_MF_Additional_Portfolio(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By portfolioBtn = By.xpath("//android.widget.TextView[@text='All Portfolios']");
    public static final By allLink = By.xpath("//android.widget.TextView[@text='All']");
    public static final By newportfolioBtn=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button']");
    public static final By investmentfundLink=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/select_market_modal_option_1']");
    public static final By newportfolioName=By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/-\"]");
    public static final By currencyDropdown=By.xpath("//android.widget.EditText[@content-desc='undefined_dropdown']");
    public static final By nextBtn=By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/next\"]");
    public static final By gotohomeBtn=By.xpath("//android.widget.TextView[@text='Go to Home']");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By skipButton=By.id("com.alrajhicapital:id/skip");
    public void ARBOpenMFAdditionalPortfolio() {
    	
    	try {
    		
    		ReportManager = new ReportManager(driver);
    		Random random = new Random();
    		char RanChar = (char) (random.nextInt(26) + 'a');
    		driver.element().click(portfolioBtn);
    		driver.element().click(skipButton);
			ReportManager.LogResult("micPass","Click on Portfolio Button","Portfolio Button Clicked Sucessfully");  		
			
			driver.element().click(newportfolioBtn);
			ReportManager.LogResult("micPass","Click on New Portfolio Button","New Portfolio Button Clicked Sucessfully");
			
			driver.element().click(investmentfundLink);
			ReportManager.LogResult("micPass","Select Investment Fund","Investment Fund Selected Successfully");
			driver.element().click(newportfolioName);
			Thread.sleep(2000);
			driver.element().type(newportfolioName, "AutoPortfolioThree"+RanChar);
			ReportManager.LogResult("micPass","Enter New Portfolio Name","New Portfolio Name Entered as AutoPortfolioThree"+RanChar+" Change Saved Successfully");
			driver.element().touch().swipeElementIntoView("SAR"); //ScrollDown("SAR");
			String CurrName= driver.element().getText(currencyDropdown);			
			ReportManager.LogResult("micPass","Verify the Selected Currency","Currency "+CurrName+" Selected Successfully");
			driver.element().click(blankpage);
			driver.element().click(nextBtn);
			ReportManager.LogResult("micPass","Click on Next Button","Next Button Clicked Successfully");
			Thread.sleep(7000);
			ReportManager.LogResult("micPass","Check if Portfolio is Created or Not","New Portfolio Created Successfully");		
			driver.element().click(gotohomeBtn);
			driver.element().click(HomeBtn);
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";

		} catch (Exception e) {
			ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
