package Pages.Superapp.Android;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

public class Smoke_AM_VerifyBuyOrder {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public Smoke_AM_VerifyBuyOrder(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By discoverMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By gotitBTN=By.id("com.alrajhicapital:id/Got_it");
    public static final By exploreStock=By.id("com.alrajhicapital:id/if_explore_funds");
    public static final By skipBTN=By.id("com.alrajhicapital:id/skip");
    public static final By selectStock=By.id("com.alrajhicapital:id/if_funds_product_fund_0");
    public static final By buyBTN=By.id("com.alrajhicapital:id/invest_button");
    public static final By stockQTY=By.id("com.alrajhicapital:id/if_invest_amount_input");
    public static final By placeOrder=By.id("com.alrajhicapital:id/if_place_order_button");
    public static final By AchBTN=By.id("com.alrajhicapital:id/modal_first_button");
    public static final By confirmCheckBox=By.id("com.alrajhicapital:id/confirm_test_check_box");
    public static final By confirmBTN=By.id("com.alrajhicapital:id/modal_first_button");
    public static final By successMessage=By.xpath("//android.widget.TextView[@text='Your subscription has been successfully received']");
    public static final By BacktoProdPage=By.xpath("//android.widget.TextView[@text='Back to the products page']");
    public static final By backBTN=By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By scroll=By.id("com.alrajhicapital:id/if_invest_scroll_view");
    
    public void AMVerifyBuyOrder() {
    	
    	try {
    		
    		ReportManager = new ReportManager(driver);    		
    		driver.element().click(discoverMenu);
			ReportManager.LogResult("micPass","Click on Discover Menu","Discover Menu Clicked Sucessfully");
			ReportManager.clickGotit();
			//driver.element().waitToBeReady(gotitBTN).click(gotitBTN);
			ReportManager.LogResult("micPass","Click on Settings Link","Settings Link Clicked Sucessfully");
			driver.element().touch().swipeElementIntoView("Explore Funds");
			driver.element().click(exploreStock);
			ReportManager.LogResult("micPass","Click on Explore Funds","Explore Funds Link Clicked Sucessfully");
			ReportManager.clickSkip();
			//driver.element().waitToBeReady(skipBTN).click(skipBTN);
			ReportManager.LogResult("micPass","Click on Skip button","Skip button Clicked Sucessfully");
			driver.element().click(selectStock);
			ReportManager.LogResult("micPass","Select the Funds to Perform Buy Order","Funds Selected Successfully");
			driver.element().click(buyBTN);
			ReportManager.LogResult("micPass","Click on Invest Button","Invest Button Clicked Successfully");
			Thread.sleep(5000);
			driver.element().touch().swipeElementIntoView(scroll, stockQTY, SwipeDirection.DOWN);
			//driver.element().click(stockQTY);
			//Thread.sleep(10000);
			driver.element().typeAppend(stockQTY, "15");
			ReportManager.LogResult("micPass","Enter the Buy Qty","Buy Qty Entered Successfully");
			driver.element().touch().hideNativeKeyboard();
			driver.element().click(placeOrder);
			ReportManager.LogResult("micPass","Click on Place Order Buy Button","Place Order Buy Button Clicked Successfully");
			driver.element().click(AchBTN);
			ReportManager.LogResult("micPass","Click on Acknowledge Button","Acknowledge Button Clicked Successfully");
			driver.element().click(confirmCheckBox);
			ReportManager.LogResult("micPass","Click on Conformation CheckBox","Conformation CheckBox Clicked Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
//			Thread.sleep(30000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();
		    Thread.sleep(10000);
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(BacktoProdPage);
				ReportManager.navigatetoHome();
				//driver.element().waitToBeReady(skipBTN).click(skipBTN);
				//ReportManager.LogResult("micPass","Click on Skip button","Skip button Clicked Sucessfully");
//				driver.element().click(backBTN);
//				driver.element().click(backBTN);
//				driver.element().click(backBTN);
//				driver.element().click(backBTN);
				BaseTest.executionStatus="Success";
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on Place Order in SM");
			}	
			
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Edit Personal Info","Error on Edit Personal Info: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
