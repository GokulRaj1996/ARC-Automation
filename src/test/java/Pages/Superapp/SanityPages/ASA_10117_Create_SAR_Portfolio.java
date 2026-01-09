package Pages.Superapp.SanityPages;

import Helper.JsonReaderutils;
import Helper.utils;
import Pages.Superapp.Android.Survey;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_10117_Create_SAR_Portfolio {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_10117_Create_SAR_Portfolio(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By portfolioBtn = By.id("com.alrajhicapital:id/home_portfolios_press");
    public static final By allLink = By.xpath("//android.widget.TextView[@text='All']");
    public static final By newportfolioBtn=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button']");
    public static final By investmentfundLink=By.id("com.alrajhicapital:id/select_market_modal_option_1");
																	//android.view.ViewGroup[@resource-id="com.alrajhicapital:id/select_market_modal_option_1"]

	public static final By newportfolioName=By.id("com.alrajhicapital:id/asset_new_portfolio_name_input");
    public static final By currencyDropdown=By.id("com.alrajhicapital:id/asset_new_portfolio_currency_dropdown");
    public static final By nextBtn=By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/next\"]");
    public static final By gotohomeBtn=By.xpath("//android.widget.TextView[@text='Go to Home']");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By skipButton=By.id("com.alrajhicapital:id/skip");
    public static final By btnOK=By.xpath("//android.widget.TextView[@text='Ok']");
    public void createSARportfolio() {
    	
    	try {
    		
    		ReportManager = new ReportManager(driver);
          	driver.element().click(portfolioBtn);
				ReportManager.clickSkip();
			ReportManager.LogResult("micPass","Click on Portfolio Button","Portfolio Button Clicked Sucessfully");
			driver.element().click(newportfolioBtn);
			ReportManager.LogResult("micPass","Click on New Portfolio Button","New Portfolio Button Clicked Sucessfully");
			driver.element().click(investmentfundLink);
			ReportManager.LogResult("micPass","Select Investment Fund","Investment Fund Selected Successfully");
			driver.element().click(newportfolioName);
		driver.element().type(newportfolioName, JsonReaderutils.getValueByKey("Testdata","newportfolioName"));
			ReportManager.LogResult("micPass","Enter New Portfolio Name","New Portfolio Name Entered as AutoPortfolioThree Change Saved Successfully");
			driver.element().touch().swipeElementIntoView("SAR"); //ScrollDown("SAR");
			String CurrName= driver.element().getText(currencyDropdown);
			System.out.println(CurrName);
			ReportManager.LogResult("micPass","Verify the Selected Currency","Currency "+CurrName+" Selected Successfully");
			driver.element().click(blankpage);
			//Thread.sleep(2000);
			utils.waitForElementToPresent(driver,nextBtn,5);
			driver.element().click(nextBtn);
			ReportManager.LogResult("micPass","Click on Next Button","Next Button Clicked Successfully");
		//	Thread.sleep(5000);
			Boolean elementStatus=null;
			new Survey(driver).closeSurvey();
			try {
				//Thread.sleep(2000);
				utils.waitForElementToPresent(driver,gotohomeBtn,5);
				elementStatus=driver.getDriver().findElement(gotohomeBtn).isDisplayed();
			} catch (Exception e) {
				// TODO: handle exception
				elementStatus=false;
			}
			if (elementStatus) {
				driver.element().click(gotohomeBtn);
				ReportManager.LogResult("micPass","Check if Portfolio is Created or Not","New Portfolio Created Successfully");		
				ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}else {
				driver.element().click(btnOK);
				ReportManager.LogResult("micPass","Verify Error","Getting Message : Another portfolio request exists still under progress");
			//	ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}
			

		} catch (Exception e) {
			ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
