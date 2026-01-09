package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;

public class ASA_16649_Verify_Liquidate_Portfolio {
	public SHAFT.GUI.WebDriver driver;
	 ReportManager ReportManager;
	public ASA_16649_Verify_Liquidate_Portfolio(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By portfolioBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/sm_my_portfolios\"]");
    public static final By SaudiMarket = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/sm_pill\"]");
    public static final By firstPortfolio=By.xpath("//android.widget.TextView[contains(@text,'AutomationPF')]");
    public static final By threeDOTSBtn=By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/app_bar_right_icon_1\"]");
    public static final By liquidatePortfolio=By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/sm_portfolios_three_dots_button_8\"]");    
    public static final By SelectHolding=By.id("com.alrajhicapital:id/select_holdings");
    public static final By LiqHolding=By.xpath("//android.widget.TextView[@text=\"Al Rajhi Bank\"]");
    public static final By scrollView=By.xpath("//android.widget.ScrollView");
    public static final By continueBTN=By.id("com.alrajhicapital:id/sm_liquidate_holdings_continue_liquidate_button");
    public static final By editValues = By.xpath("//android.widget.TextView[@text=\"Edit values\"]");
    public static final By noofStocks = By.xpath("(//android.widget.EditText[@content-desc=\"undefined_0\"])[1]");
    public static final By saveBTN = By.xpath("//android.widget.TextView[@text=\"Save\"]");
    public static final By LigHoldingBTN = By.id("com.alrajhicapital:id/sm_liquidate_holdings_continue_liquidate_button");
    public static final By LigConfirmBtn = By.id("com.alrajhicapital:id/first_button");
    public static final By backtoOrderBTN = By.xpath("//android.widget.TextView[@text=\"View Orders\"]");
    public static final By orderSearchBTN = By.id("com.alrajhicapital:id/sm_order_search_header_button");
    public static final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By skipButton=By.id("com.alrajhicapital:id/skip");
    public void Liquidate_Portfolio() {
    	
    	try {
    		
    		ReportManager=new ReportManager(driver);

			driver.element().click(firstPortfolio);
			ReportManager.LogResult("micPass","Select Portfolio","Portfolio Selected Sucessfully");			
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,threeDOTSBtn,5);
			driver.element().click(threeDOTSBtn);			
			ReportManager.LogResult("micPass","Click on Three Dots (...)","Three Dots (...) Clicked Successfully");
			Thread.sleep(3000);
						new TouchAction((PerformsTouchActions) driver.getDriver())
			  .press(PointOption.point(532, 1234))
			  .moveTo(PointOption.point(548, 694))
			  .release()
			  .perform();

			driver.element().click(liquidatePortfolio);
			ReportManager.LogResult("micPass","Click on Liqidate Portfolio","Liqidate Portfolio Clicked Successfully");			
			driver.element().click(SelectHolding);
			ReportManager.LogResult("micPass","Click on No-I want to Select Holdings","No-I want to Select Holdings Clicked Successfully");
			driver.element().click(LiqHolding);
			ReportManager.LogResult("micPass","Select the Al-Rajhi Bank Holding","Al-Rajhi Bank Holding Has been Selected Successfully");
			driver.element().click(continueBTN);
			ReportManager.LogResult("micPass","Click on Continue Button","Continue Button Clicked Successfully");
			driver.element().click(editValues);
			ReportManager.LogResult("micPass","Click on Edit Values","Edit Values Clicked Successfully");
			driver.element().clear(noofStocks);
			driver.element().type(noofStocks,"10");
			driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass","Enter the No of Stocks","No of Stocks Enteted as 10");
			driver.element().click(saveBTN);
			ReportManager.LogResult("micPass","Click on Save Button","Data Saved Successfully");
			driver.element().click(LigHoldingBTN);
			ReportManager.LogResult("micPass","Click on Liquidate Holdings Button","Liquidate Holdings Button Clicked Successfully");
			driver.element().click(LigConfirmBtn);
			ReportManager.LogResult("micPass","Click on Yes, Liquidate Button","Yes, Liquidate Button Button Clicked Successfully");
			driver.element().click(backtoOrderBTN);
			ReportManager.LogResult("micPass","Click on View-Order Button","Yes,  View-Order Button Clicked Successfully");
			boolean elementstus=driver.element().isElementDisplayed(orderSearchBTN);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Verify the Order Page", "Order Page Loaded Successfully");						
			}else {
				ReportManager.LogResult("misFail", "Verify the Order Page", "Error on Loading Order Page");	
			}	
			driver.element().click(skipButton);
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Liquidate Portfolio","Error on Verify Liquidate Portfolio: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
