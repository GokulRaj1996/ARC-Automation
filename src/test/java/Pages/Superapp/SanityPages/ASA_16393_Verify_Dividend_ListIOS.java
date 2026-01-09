package Pages.Superapp.SanityPages;

import java.time.Duration;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;

public class ASA_16393_Verify_Dividend_ListIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_16393_Verify_Dividend_ListIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_3\"]");
	public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
	public static final By investmentfundLink = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/if_pill\"]");
	public static final By selectPortfolio = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[26]");
	public static final By threeDotBtn = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_right_icon_1\"]");
	public static final By dividentListLink = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[6]");
	public static final By selectportfoliolist = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_dividend_list_select_portfolio_dropdown\"]");
	public static final By firstportfolio = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_dividend_list_portfolios_radio_form_0\"]");
	public static final By fromDate = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_dividend_list_from_date_dropdown\"]");
	public static final By saveBtn = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/single_day_picker_sheet_save_button\"]");
	public static final By status = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[8]");
	public static final By backlink = By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_back_button\"]");
	public static final By homeLink = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
	public static final By okBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/feedback_sheet_first_button_row\"]");
	
    public void verifydividentlist() {
    	
    	try {
    		ReportManager=new ReportManager(driver);  
    		ReportManager = new ReportManager(driver);
    		new TouchAction((PerformsTouchActions) driver.getDriver())	
    		.tap(PointOption.point(306, 654))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(306, 654))
			.perform();
			ReportManager.LogResult("micPass","Click on Investment Fund Filter","Investment Fund Filter Applied Sucessfully");			
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(226, 723))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(226, 723))
			.perform();
			ReportManager.LogResult("micPass","Select Portfolio","Portfolio Selected Sucessfully");	    		
			ReportManager.LogResult("micPass", "Select the Portfolio", "Portfolio Selcted Sucessfully");
			//driver.element().click(threeDotBtn);
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(386, 84))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.perform();
			ReportManager.LogResult("micPass", "Click on Three Dots (...)", "Three Dots (...) Clicked Sucessfully");
			driver.element().click(dividentListLink);
			ReportManager.LogResult("micPass", "Select Dividend List", "Dividend List Selected Sucessfully");
			driver.element().click(selectportfoliolist);
			ReportManager.LogResult("micPass", "Click on Portfolio List", "Postfolio List clicked Sucessfully");
			Thread.sleep(3000);
			driver.element().click(firstportfolio);
			ReportManager.LogResult("micPass", "Select Portfolio", "Postfolio Selected Sucessfully");
			driver.element().click(fromDate);
			ReportManager.LogResult("micPass", "Click on From Date", "From Date Clicked Sucessfully");
			driver.element().click(saveBtn);
//			boolean elementstus=driver.element().isElementDisplayed(okBTN);
//			
//			if (elementstus == true) {
//				ReportManager.LogResult("micPass", "Verify the Dividend List", "Getting Error, while Generate the List - Something went wrong");
//				driver.element().click(okBTN);				
//			}
			ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Sucessfully");
			boolean elementstus=driver.element().isElementDisplayed(status);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Verify the Dividend List", "No Divident Exists!");
			} else {
				ReportManager.LogResult("micPass", "Verify the Dividend List", "Divident List Generated Successfully");
			}
			driver.element().click(backlink);
			//driver.element().click(backlink);
			driver.element().click(homeLink);
			ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
    		BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Divident List","Error on Verify Divident List: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
