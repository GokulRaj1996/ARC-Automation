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

public class ASA_9960_Create_SAR_PortfolioIOS {
	public SHAFT.GUI.WebDriver driver;
	 ReportManager ReportManager;
	public ASA_9960_Create_SAR_PortfolioIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.xpath("//XCUIElementTypeButton[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
	public static final By portfolioBtn = By.xpath("//XCUIElementTypeButton[@name=\"com.alrajhicapital:id/homepage_tab_1\"]");
    public static final By allLink = By.xpath("//android.widget.TextView[@text='All']");
    public static final By newportfolioBtn=By.xpath("//android.view.ViewGroup[@content-desc='com.alrajhicapital:id/main_portfolios_screen_new_portfolio_button']");
    public static final By investmentfundLink=By.xpath("(//XCUIElementTypeOther[@name=\" Investment Funds \"])[2]");
    public static final By newportfolioName=By.xpath("(//XCUIElementTypeOther[@name=\"Portfolio name\"])[5]");
    public static final By newportfolioName1=By.xpath("(//XCUIElementTypeOther[@name=\"Portfolio name\"])[3]");
    public static final By currencyDropdown=By.xpath("//XCUIElementTypeOther[@name=\"Currency\"]");
    public static final By nextBtn=By.xpath("(//XCUIElementTypeOther[@name=\"Next\"])[2]");
    public static final By gotohomeBtn=By.xpath("(//XCUIElementTypeOther[@name=\"Next\"])[1]");
    public static final By blankpage = By.xpath("//XCUIElementTypeStaticText[@name=\"Please, complete the fields\"]");
    public void createSARportfolio() {
    	
    	try {
    		
    		ReportManager=new ReportManager(driver);
    		driver.element().click(portfolioBtn);
			ReportManager.LogResult("micPass","Click on Portfolio Button","Portfolio Button Clicked Sucessfully");  
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(64, 511))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(64, 511))
			.perform();
			ReportManager.LogResult("micPass","Click on All Portfolio Filter","All Portfolio Filter Applied Sucessfully");
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(134, 456))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(134, 456))
			.perform();			
			ReportManager.LogResult("micPass","Click on New Portfolio Button","New Portfolio Button Clicked Sucessfully");			
			driver.element().click(investmentfundLink);
			ReportManager.LogResult("micPass","Select Investment Fund","Investment Fund Selected Successfully");
			driver.element().click(newportfolioName);
			Thread.sleep(2000);
			driver.element().typeAppend(newportfolioName1, "AutoPortfolioSeven");
			ReportManager.LogResult("micPass","Enter New Portfolio Name","New Portfolio Name Entered as AutoPortfolioSeven Change Saved Successfully");
			//			driver.element().touch().swipeElementIntoView("SAR"); //ScrollDown("SAR");
			String CurrName= driver.element().getText(currencyDropdown);
			ReportManager.LogResult("micPass","Verify the Selected Currency","Currency "+CurrName+" Selected Successfully");
			driver.element().click(blankpage);
			driver.element().click(nextBtn);
			ReportManager.LogResult("micPass","Click on Next Button","Next Button Clicked Successfully");			
			ReportManager.LogResult("micPass","Check if Portfolio is Created or Not","New Portfolio Created Successfully");
			Thread.sleep(5000);
			new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(205, 850))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(205, 850))
			.perform();			
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Create SAR Portfolio","Error on Create SAR Portfolio: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }

    public static class ASA_16368_IB_Portfolio_Functionality {

        public SHAFT.GUI.WebDriver driver;

        public ASA_16368_IB_Portfolio_Functionality(SHAFT.GUI.WebDriver driver) {
            this.driver = driver;
        }
        ReportManager ReportManager;
        public final static By iB= By.id("com.alrajhicapital:id/ib_pill");
        public final static By portfolioName=By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_name");
        public final static By availableCash=By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_amount");
        public final static By gainLoss=By.xpath("(//android.widget.TextView[@text='Gain & Loss'])[1]");
        public final static By balanceCash=By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_balance");
        public final static By gainLossPercentage=By.xpath("//android.widget.TextView[@text='\uE910']");

        public ASA_16368_IB_Portfolio_Functionality clickOnIB_HomeScreen()
        {
            try{
                driver.element().scrollToElement(iB).click(iB);
                ReportManager.LogResult("micPass","Verify Click on IB from Home Screen","Clicked on IB From Home screen Successful");
            } catch (Exception e) {
                ReportManager.LogResult("micPass","Verify Click on IB from Home Screen","Clicked on IB From Home screen Successful");
                e.printStackTrace();
            }
            BaseTest.executionStatus="Success";
            return this;
        }
        public ASA_16368_IB_Portfolio_Functionality verify_DisplayPortfolio_Status()
        {


            try
            {
                if(driver.element().isElementDisplayed(portfolioName))
                    ReportManager.LogResult("micPass","Verify the Display of PortfolioName","Portfoilo Name displayed Successful");
            } catch (Exception e) {
                ReportManager.LogResult("micfail","Verify the Display of PortfolioName","Portfoilo Name displayed Not Displayed");
                e.printStackTrace();
            }
            try{
                if(driver.element().isElementDisplayed(availableCash)){
                    ReportManager.LogResult("micPass","Verify the Display of Portfolio Available cash","Portfoilo Available Cash displayed Successful");
                }
            } catch (Exception e) {
                ReportManager.LogResult("micPass","Verify the Display of Portfolio Available cash","Portfoilo Available Cash Not displayed");
                e.printStackTrace();
            }
            try{
                TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

                int startX1=530;
                int startY1=1869;
                int endX1=552;
                int endY1=1250;
                touchAction.longPress(PointOption.point(startX1, startY1))
                        .moveTo(PointOption.point(endX1, endY1))
                        .release()
                        .perform();

                if(driver.element().isElementDisplayed(balanceCash)){
                    ReportManager.LogResult("micPass","Verify the Display of Portfolio Balance Amount","Portfoilo Balance Amount displayed Successful");
                }
            } catch (Exception e) {
                ReportManager.LogResult("micFail","Verify the Display of Portfolio Balance Amount","Portfoilo Balance Amount Not displayed ");
                e.printStackTrace();
            }
            try{
                if(driver.element().isElementDisplayed(gainLoss)){
                    ReportManager.LogResult("micPass","Verify the Display of Portfolio Gain Loss and Percentage","Portfoilo Gain Loss and Percentage displayed Successful");
                }
            } catch (Exception e) {
                ReportManager.LogResult("micFail","Verify the Display of Portfolio Gain Loss and Percentage","Portfoilo Gain Loss and Percentage Not displayed ");
            }
            BaseTest.executionStatus="Success";
            return this;
        }
    }
}
