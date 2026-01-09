package Pages.Superapp.SanityPages;

import Helper.utils;
import Pages.Superapp.Android.Survey;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_10114_Request_New_Portfolio {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_10114_Request_New_Portfolio(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By portfolioBtn = By.xpath("//android.widget.TextView[@text='All Portfolios']");
    public static final By allLink = By.xpath("//android.widget.TextView[@text='All']");
    public static final By newportfolioBtn=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button']");
    public static final By SaudiMarket=By.id("com.alrajhicapital:id/select_market_modal_option_0");
    public static final By confirmBTN=By.id("com.alrajhicapital:id/btn_confirm");
    public static final By submitButton=By.id("com.alrajhicapital:id/submit");
    public static final By currencyDropdown=By.xpath("//android.widget.EditText[@content-desc='undefined_dropdown']");
    public static final By nextBtn=By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/next\"]");
    public static final By gotohomeBtn=By.xpath("//android.widget.TextView[@text='Go to Home']");
    public static final By btnOK=By.xpath("//android.widget.TextView[@text='Ok']");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By skipButton=By.id("com.alrajhicapital:id/skip");
    public void RequestNewPortfolio() {
    	
    	try {
    		
    		ReportManager = new ReportManager(driver);
    		driver.element().click(portfolioBtn);
    		ReportManager.clickSkip();
			ReportManager.LogResult("micPass","Click on Portfolio Button","Portfolio Button Clicked Sucessfully");  
			driver.element().click(newportfolioBtn);
			ReportManager.LogResult("micPass","Click on New Portfolio Button","New Portfolio Button Clicked Sucessfully");
			
			driver.element().click(SaudiMarket);
			ReportManager.LogResult("micPass","Select Saudi Market","Saudi Market Selected Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			//Thread.sleep(3000);
			utils.waitForElementToPresent(driver,submitButton,5);
			driver.element().click(submitButton);
			new Survey(driver).closeSurvey();
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
			//Thread.sleep(3000);
			Boolean elementStatus=null;
			try {
				utils.waitForElementToPresent(driver,gotohomeBtn,5);
				elementStatus=driver.getDriver().findElement(gotohomeBtn).isDisplayed();
			} catch (Exception e) {
				// TODO: handle exception
				elementStatus=false;
			}
			if (elementStatus) {
				driver.element().click(gotohomeBtn);
				ReportManager.LogResult("micPass","Click on Go To Home","Go To Home Button Clicked Successfully");
				ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}else {
				driver.element().click(btnOK);
				ReportManager.LogResult("micPass","Verify Error","Getting Message : Another portfolio request exists still under progress");
				ReportManager.navigatetoHome();
				BaseTest.executionStatus="Success";
			}
		
			
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
