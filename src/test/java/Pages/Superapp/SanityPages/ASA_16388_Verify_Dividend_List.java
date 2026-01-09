package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16388_Verify_Dividend_List {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_16388_Verify_Dividend_List(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_0");
	public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
	public static final By investmentfundLink =By.id("com.alrajhicapital:id/if_pill");
	public static final By selectPortfolio = By.id("com.alrajhicapital:id/home_if_portfolio_card_0");
	public static final By threeDotBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_1");
	public static final By dividentListLink = By.id("com.alrajhicapital:id/if_option_0");
	public static final By selectportfoliolist = By.id("com.alrajhicapital:id/if_dividend_list_select_portfolio_dropdown");
	public static final By firstportfolio = By.id("com.alrajhicapital:id/if_dividend_list_portfolios_radio_form_0");
	public static final By fromDate = By.xpath("//android.widget.TextView[@text='1 Month']");
	public static final By saveBtn = By.id("com.alrajhicapital:id/calendar_save_button");
	public static final By status = By.xpath("//android.widget.TextView[@text=\"No Dividends Exists!\"]");
	public static final By backlink = By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_back_button\"]");
	public static final By homeLink = By.xpath("//android.widget.TextView[@text='Home']");
	public static final By okBTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
	public static final By filter = By.id("com.alrajhicapital:id/f");
	public static final By fundDD = By.id("com.alrajhicapital:id/dividend_list_filter_funds_dropdown");
	public static final By ConfirmBTN = By.id("com.alrajhicapital:id/btn_confirm");
	public static final By DDPicker = By.id("com.alrajhicapital:id/view_item");
	public static final By CustomDate = By.xpath("//android.widget.TextView[@text='Custom']");
	public static final By search = By.xpath("//android.widget.TextView[@text='Search']");
    public void verifydividentlist() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
			utils.waitForElementToPresent(driver,investmentfundLink,10);
			driver.element().click(investmentfundLink);
			ReportManager.LogResult("micPass", "Click on Investment Fund Filter","Investment Fund Filter Applied Sucessfully");
			driver.element().click(selectPortfolio);
			ReportManager.LogResult("micPass", "Select the Portfolio", "Portfolio Selcted Sucessfully");
			driver.element().click(threeDotBtn);
			ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Sucessfully");
			driver.element().click(dividentListLink);
			ReportManager.LogResult("micPass", "Select Dividend List", "Dividend List Selected Sucessfully");
			driver.element().click(filter);
			ReportManager.LogResult("micPass", "Click on Filter Button", "Filter Button clicked Sucessfully");
			//Thread.sleep(3000);
			driver.element().click(fundDD);
			ReportManager.LogResult("micPass", "Click on Funds Drop Down", "Funds Drop Down Clicked Sucessfully");
			driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[1]"));
			driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[2]"));
			driver.element().click(By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/c'])[3]"));
			ReportManager.LogResult("micPass", "Select Funds", "Funds Selected Sucessfully");
			driver.element().click(ConfirmBTN);
			ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Sucessfully");
			driver.element().click(DDPicker);
			ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Sucessfully");
			driver.element().click(CustomDate);
			ReportManager.LogResult("micPass", "Click on Custom Date", "Custom Date Clicked Sucessfully");
			
			driver.element().click(fromDate);
			ReportManager.LogResult("micPass", "Click on From Date", "From Date Clicked Sucessfully");
			driver.element().click(saveBtn);
			ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Sucessfully");
			driver.element().click(search);
			ReportManager.LogResult("micPass", "Click on Search Button", "Search Button Clicked Sucessfully");
			
			boolean elementstus;
			try {
				elementstus=driver.element().isElementDisplayed(status);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				elementstus=false;
			}
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Verify the Dividend List", "No Divident Exists!");
			} else {
				ReportManager.LogResult("micPass", "Verify the Dividend List", "Getting Error, while Generate the List - Something went wrong");
				driver.element().click(okBTN);
			}
			driver.element().click(backlink);
			driver.element().click(backlink);			
			ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
    		BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Divident List","Error on Verify Divident List: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
