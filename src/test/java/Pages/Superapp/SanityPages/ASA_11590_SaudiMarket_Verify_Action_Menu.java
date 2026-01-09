package Pages.Superapp.SanityPages;

import java.util.Random;

//import org.bouncycastle.asn1.cmp.Challenge.Rand;
import Helper.utils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_11590_SaudiMarket_Verify_Action_Menu {
	public SHAFT.GUI.WebDriver driver;
ReportManager ReportManager;
	public ASA_11590_SaudiMarket_Verify_Action_Menu(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By portfolioBtn = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/b']");
    public static final By SaudiMarket = By.id("com.alrajhicapital:id/sm_pill");
    public static final By firstPortfolio=By.id("com.alrajhicapital:id/home_sm_portfolio_card_0_portfolio_name");
    public static final By threeDOTSBtn=By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    public static final By gainloss=By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_1");    
    public static final By SelectDate=By.id("com.alrajhicapital:id/sm_portfolios_gain_loss_dropdown_2_dropdown");
    public static final By customdatedropdwon =By.xpath("//android.widget.TextView[@text='Custom']");
    public static final By selectmonth = AppiumBy.accessibilityId("Last month");
    public static final By dTPickersaveBTN =By.xpath("//android.widget.TextView[@text=\"Save\"]");
    public static final By gainLossDetails =By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[23]");
    public static final By backBTN =By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By renamePortfolio =By.id("com.alrajhicapital:id/sm_portfolios_three_dots_button_3");
    public static final By newportfolioName =By.id("com.alrajhicapital:id/sm_rename_portfolio_input");    
    public static final By confirmBTN=By.id("com.alrajhicapital:id/sm_rename_portfolio_confirm_button");
    public static final By successMessage=By.xpath("//android.widget.TextView[@text=\"The portfolio has been renamed successfully.\"]");
    public static final By doneBTN=By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");

    public void verifyActionMenu() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		Random rand = new Random();
    		int RN=rand.nextInt(99);
    		
//    		driver.element().click(portfolioBtn);
//			ReportManager.LogResult("micPass","Click on Portfolio Button","Portfolio Button Clicked Sucessfully");			
			driver.element().click(SaudiMarket);
			ReportManager.LogResult("micPass","Click on Saudi Market Portfolio Filter","Saudi Market Portfolio Filter Applied Sucessfully");			
			driver.element().click(firstPortfolio);
			ReportManager.LogResult("micPass","Select Portfolio","Portfolio Selected Sucessfully");			
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,threeDOTSBtn,4);
			driver.element().click(threeDOTSBtn);
			ReportManager.LogResult("micPass","Click on Three Dots (...)","Three Dots (...) Clicked Successfully");
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,gainloss,4);
			driver.element().click(gainloss);
			ReportManager.LogResult("micPass","Click on Gain&Loss Section","Gain&Loss Section Clicked Successfully");
					driver.element().click(backBTN);
			ReportManager.LogResult("micPass","Click on Back Button","Back Button Clicked Successfully");
			driver.element().click(threeDOTSBtn);
			ReportManager.LogResult("micPass","Click on Three Dots (...)","Three Dots (...) Clicked Successfully");
			//Thread.sleep(2000);
			utils.waitForElementToPresent(driver,renamePortfolio,4);

			driver.element().click(renamePortfolio);
			ReportManager.LogResult("micPass","Click on Rename Portfolio Section","Rename Portfolio Section Clicked Successfully");
			System.out.println(Integer.toString(RN));
			driver.element().type(newportfolioName,"AutomationPF"+Integer.toString(RN));
			ReportManager.LogResult("micPass","Enter the New PortfolioName","New Portfolio Name Entered Successfully Clicked Successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click on Confirm Button","Confirm Button Clicked Successfully");
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,successMessage,4);
			boolean elementstus=driver.element().isElementDisplayed(successMessage);
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(doneBTN);
				ReportManager.LogResult("micPass","Click on Done Button","Done Button Clicked Successfully");			
				BaseTest.executionStatus="Success";
				ReportManager.navigatetoHome();
			}else {
				ReportManager.LogResult("micFail", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
			}
		
		
    	} catch (Exception e) {
			ReportManager.LogResult("micFail","Verify Rename Portfolio","Error onRename Portfolio: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
