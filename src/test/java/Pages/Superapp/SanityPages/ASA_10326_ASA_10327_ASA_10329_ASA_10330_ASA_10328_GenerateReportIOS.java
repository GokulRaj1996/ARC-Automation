	
package Pages.Superapp.SanityPages;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
//import com.beust.ah.A;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReportIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_10326_ASA_10327_ASA_10329_ASA_10330_ASA_10328_GenerateReportIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
	public static final By saudimarketLink =By.xpath("//XCUIElementTypeOther[@name=\"Saudi Market\"]");
    public static final By reportingLink =AppiumBy.accessibilityId("com.alrajhicapital:id/sm_portfolio_reporting");
    public static final By gainlossReportlink =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_0");
    public static final By gainlossReportlink1 =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_0");
    public static final By onlinestatementreportLink =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_1");
    public static final By onlinestatementreportLink1 =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_1");
    public static final By orderscarchreportLink =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_2");
    public static final By orderscarchreportLink1 =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_2");
    public static final By cashtransferreportLink = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_3");
    public static final By cashtransferreportLink1 =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_3");
    public static final By localmarketreportlink =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_4");
    public static final By localmarketreportlink1 =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_4");
    public static final By selectportfolio =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_gain_loss_select_portfolio");
    public static final By selectportfolioOnlineStatement =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/reporting_online_statement_select_portfolio_input\"]");
    public static final By selectportfolioOrderSearch =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/reporting_order_search_select_portfolio_input\"]");
    public static final By selectportfolioCashTransfer =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/reporting_cash_transfer_select_portfolio_input\"]");
    public static final By selectportfolioLMT =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/reporting_local_market_transaction_select_portfolio_input\"]");
    public static final By portfolioName =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_gain_loss_select_portfolio_0");
    public static final By datepicker =By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/reporting_gain_loss_date_period_input\"]");
    public static final By datepickerOnlineStatement =By.xpath("//android.widget.EditText[@content-desc='com.alrajhicapital:id/reporting_online_statement_date_period_input']");
    public static final By datepickerOrderScarch =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_order_search_date_period_input\"]");
    public static final By datepickerCashTransfer =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_cash_transfer_date_period_input\"]");
    public static final By datepickerLTM =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_local_market_transaction_date_period_input\"]");
    public static final By customdatedropdwon =By.xpath("//android.widget.TextView[@text='Custom']");
    public static final By selectmonth =By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[87]");
    public static final By saveBTN =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/calendar_save_button\"]");
    public static final By searchBTN =AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_gain_loss_search");
    public static final By searchBTNOnlineStatement =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/reporting_online_statement_search\"]");
    public static final By searchBTNOrderScarch =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/reporting_order_search_search\"]");
    public static final By searchBTNCashTransfer =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/reporting_cash_transfer_search\"]");
    public static final By searchBTNLTM =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/reporting_local_market_transaction_search\"]");
    public static final By downlaodBtn =By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/app_bar_right_icon_1']");
    public static final By selectfolder =By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    public static final By foldername =By.xpath("//android.widget.Button[@text='Download']");
    public static final By allowBTN =By.xpath("//android.widget.Button[@resource-id='android:id/button1']");
    public static final By backBTN =By.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/app_bar_back_button\"]");
    public static final By nodataTXT =By.xpath("//android.widget.TextView[@text='No Reports']");  
    public static final By allfliter =By.xpath("//android.widget.TextView[@text='All']");
    public static final By buyfilter =By.xpath("//android.widget.TextView[@text='Buy']");
    public static final By sellfilter =By.xpath("//android.widget.TextView[@text='Sell']");  
    public static final By creditfilter =By.xpath("//android.widget.TextView[@text='Credit']");
    public static final By debitfilter =By.xpath("//android.widget.TextView[@text='Debit']"); 
    public static final By fromamountTXTOST =By.xpath("//android.widget.EditText[@content-desc='com.alrajhicapital:id/reporting_online_statement_from_amount_input']");
    public static final By toamountTXTOST =By.xpath("//android.widget.EditText[@content-desc='com.alrajhicapital:id/reporting_online_statement_to_amount_input']");
    public static final By fromamountTXTCT =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_cash_transfer_from_amount_input\"]");
    public static final By toamountTXTCT =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_cash_transfer_to_amount_input\"]");
    public static final By fromamountTXTLTM =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_local_market_transaction_from_amount_input\"]");
    public static final By toamountTXTLTM =By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/reporting_local_market_transaction_to_amount_input\"]");
    public static final By cashinfilter =By.xpath("//android.widget.TextView[@text='Cash In']");
    public static final By cashoutfilter =By.xpath("//android.widget.TextView[@text='Cash Out']");
    public static final By blankpage =AppiumBy.accessibilityId("//android.widget.ScrollView/android.view.ViewGroup");
    public static final By gotitBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/Got_it\"]");
    public static final By homeBtn=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
   //AppiumBy.
    public void gainlossReport(String nameofthereport,String filter) {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully"); 
			ReportManager.clickGotit();
			driver.element().click(reportingLink);
			ReportManager.LogResult("micPass","Click on Reporting Link","Reporting Link Clicked Sucessfully");
			driver.element().click(gainlossReportlink);
			ReportManager.LogResult("micPass","Select Gain/Loss Report","Gain/Loss Report Selected successfully");
			driver.element().click(selectportfolio);
			ReportManager.LogResult("micPass","Click On Select Portfolio Drop-Down","Select Portfolio Drop-Down Clicked Successfully");
			driver.element().click(portfolioName);
			ReportManager.LogResult("micPass","Select the Portfolio to Geneare the Report","Portfolio has been Selected Successfully");
			driver.element().click(searchBTN);
			ReportManager.LogResult("micPass","Click SearchBTN Button","SearchBTN Button Clicked Successfully");
			ReportManager.LogResult("micPass", "Verify the Generated Report",nameofthereport + " Generated Successfully for the Selected Period");
			driver.element().click(backBTN);
			driver.element().click(gainlossReportlink1);
			new TopBar(driver).clickOnBackTradeBtn();
			new Footer(driver).clickOnHome();
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Generate "+nameofthereport+" Report","Error on Generate "+nameofthereport+" Report \n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
	public void onlinestatment(String nameofthereport,String filter) {
	    	
	    	try {
	    		

	    		ReportManager=new ReportManager(driver);
	    		driver.element().click(burderMenu);
				ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully"); 
				ReportManager.clickGotit();
				driver.element().click(reportingLink);
				ReportManager.LogResult("micPass","Click on Reporting Link","Reporting Link Clicked Sucessfully");
				driver.element().click(onlinestatementreportLink);
				ReportManager.LogResult("micPass","Select Online Statement Report","Online Statement Report Selected successfully");
				driver.element().click(selectportfolioOnlineStatement);
				ReportManager.LogResult("micPass","Click On Select Portfolio Drop-Down","Select Portfolio Drop-Down Clicked Successfully");
				driver.element().click(portfolioName);
				ReportManager.LogResult("micPass","Select the Portfolio to Geneare the Report","Portfolio has been Selected Successfully");
				driver.element().click(searchBTNOnlineStatement);	
				ReportManager.LogResult("micPass","Click SearchBTN Button","SearchBTN Button Clicked Successfully");
				ReportManager.LogResult("micPass", "Verify the Generated Report",nameofthereport + " Generated Successfully for the Selected Period");
				driver.element().click(backBTN);				
				driver.element().click(onlinestatementreportLink1);
				new TopBar(driver).clickOnBackTradeBtn();
				new Footer(driver).clickOnHome();
				ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
				BaseTest.executionStatus="Success";
			} catch (Exception e) {
				ReportManager.LogResult("micFail","Generate "+nameofthereport+" Report","Error on Generate "+nameofthereport+" Report \n"+e.getMessage());
				e.printStackTrace();
			}
	    	  
	    }
	public void ordersearch(String nameofthereport,String filter) 	 {
    	
    	try {
    		driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully"); 
			ReportManager.clickGotit();
			driver.element().click(reportingLink);
			ReportManager.LogResult("micPass","Click on Reporting Link","Reporting Link Clicked Sucessfully");
			driver.element().click(orderscarchreportLink);
			ReportManager.LogResult("micPass","Select Order Search Report","Order Search Report Selected successfully");
			driver.element().click(selectportfolioOrderSearch);
			ReportManager.LogResult("micPass","Click On Select Portfolio Drop-Down","Select Portfolio Drop-Down Clicked Successfully");
			driver.element().click(portfolioName);
			ReportManager.LogResult("micPass","Select the Portfolio to Geneare the Report","Portfolio has been Selected Successfully");
			driver.element().click(searchBTNOrderScarch);	
			ReportManager.LogResult("micPass","Click SearchBTN Button","SearchBTN Button Clicked Successfully");
			ReportManager.LogResult("micPass", "Verify the Generated Report",nameofthereport + " Generated Successfully for the Selected Period");
			driver.element().click(backBTN);
			driver.element().click(orderscarchreportLink1);
			new TopBar(driver).clickOnBackTradeBtn();
			new Footer(driver).clickOnHome();
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Generate "+nameofthereport+" Report","Error on Generate "+nameofthereport+" Report \n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
	public void cashtransfer(String nameofthereport,String filter) {
    	
    	try {
    		
    		driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully"); 
			ReportManager.clickGotit();	
			driver.element().click(reportingLink);
			ReportManager.LogResult("micPass","Click on Reporting Link","Reporting Link Clicked Sucessfully");			
			driver.element().click(cashtransferreportLink);
			ReportManager.LogResult("micPass","Select Cash Transfer Report","Cash Transfer Report Selected successfully");
			driver.element().click(selectportfolioCashTransfer);
			ReportManager.LogResult("micPass","Click On Select Portfolio Drop-Down","Select Portfolio Drop-Down Clicked Successfully");
			driver.element().click(portfolioName);
			ReportManager.LogResult("micPass","Select the Portfolio to Geneare the Report","Portfolio has been Selected Successfully");
			driver.element().click(searchBTNCashTransfer);	
			ReportManager.LogResult("micPass","Click SearchBTN Button","SearchBTN Button Clicked Successfully");
			ReportManager.LogResult("micPass", "Verify the Generated Report",nameofthereport + " Generated Successfully for the Selected Period");
			driver.element().click(backBTN);				
			driver.element().click(cashtransferreportLink1);
			new TopBar(driver).clickOnBackTradeBtn();
			new Footer(driver).clickOnHome();
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Generate "+nameofthereport+" Report","Error on Generate "+nameofthereport+" Report \n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
	public void localmarkettrans(String nameofthereport,String filter) {
    	
    	try {
    		
    		driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully"); 
			ReportManager.clickGotit();
			driver.element().click(reportingLink);
			ReportManager.LogResult("micPass","Click on Reporting Link","Reporting Link Clicked Sucessfully");			
			driver.element().click(localmarketreportlink);
			ReportManager.LogResult("micPass","Select Cash Transfer Report","Cash Transfer Report Selected successfully");
			driver.element().click(selectportfolioLMT);
			ReportManager.LogResult("micPass","Click On Select Portfolio Drop-Down","Select Portfolio Drop-Down Clicked Successfully");
			driver.element().click(portfolioName);
			ReportManager.LogResult("micPass","Select the Portfolio to Geneare the Report","Portfolio has been Selected Successfully");
			driver.element().click(searchBTNLTM);		
			ReportManager.LogResult("micPass","Click SearchBTN Button","SearchBTN Button Clicked Successfully");
			ReportManager.LogResult("micPass", "Verify the Generated Report",nameofthereport + " Generated Successfully for the Selected Period");
			driver.element().click(backBTN);				
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(203, 463))
			.perform();
			driver.element().click(backBTN);
			new Footer(driver).clickOnHome();
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Generate "+nameofthereport+" Report","Error on Generate "+nameofthereport+" Report \n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }	
}

