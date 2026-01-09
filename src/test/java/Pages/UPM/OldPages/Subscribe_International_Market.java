package Pages.UPM.OldPages;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class Subscribe_International_Market {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public Subscribe_International_Market(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	public static final By internatinalMarket_Link = By.id("com.alrajhicapital:id/ib_pill") ;
	public static final By subscribeButton = By.id("com.alrajhicapital:id/create_new_portfolio") ;
	public static final By startTrade = By.id("com.alrajhicapital:id/subscribe_start_trade") ;
	public static final By newportfolioName=By.xpath("//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/-\"]");
	public static final By currencyDropdown=By.xpath("//android.widget.EditText[@content-desc='undefined_dropdown']");
    public static final By nextBtn=By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/next\"]");
    public static final By gotohomeBtn=By.xpath("//android.widget.TextView[@text='Go to Home']");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By submitbtn = By.id("com.alrajhicapital:id/submit");
    public static final By agreeTC = By.id("com.alrajhicapital:id/agree_submit");
    public static final By successMessage=By.xpath("//android.widget.TextView[contains(@text,'You have successfully opened an international trading account')]");
    public static final By doneBTN=By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By plusBtn=By.id("com.alrajhicapital:id/web_plus_button");
    public static final By gotoARC=By.xpath("//android.widget.TextView[contains(@text,'Redirect to Alrajhi capital')]");
    public static final By skipButton=By.id("com.alrajhicapital:id/skip"); 
    public static final By scrollH=By.xpath("(//android.widget.HorizontalScrollView)[2]");
    public static final By scrollV=By.xpath("(//android.widget.ScrollView)[1]");
    public void SubscribeInternationalMarket() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		driver.element().touch().swipeElementIntoView(scrollH, internatinalMarket_Link, SwipeDirection.LEFT);
    		driver.element().click(internatinalMarket_Link);
			ReportManager.LogResult("micPass","Click on International Market Link","International Market Link Clicked Successfully");
			Thread.sleep(5000);
			//driver.element().touch().swipeElementIntoView("Create a new portfolio");
			driver.element().touch().swipeElementIntoView(scrollV, subscribeButton, SwipeDirection.DOWN);
			driver.element().click(subscribeButton);
			ReportManager.LogResult("micPass","Click on Create New Portfolio Button","Create New Portfolio Button Clicked Successfully");			
			driver.element().click(startTrade);
			ReportManager.LogResult("micPass","Click on Subscribe & Start Trading Button","Subscribe & Start Trading Button Clicked Successfully");
			driver.element().click(submitbtn);
			ReportManager.LogResult("micPass","Click on Submit Button","Submit Button Clicked Successfully");
			driver.element().click(agreeTC);
			ReportManager.LogResult("micPass","Click on Agreed for TC Button","Agreed for TC Button Clicked Successfully");
//			Thread.sleep(30000);
			//OtpReader.otpReader();
			Actions actions = new Actions(driver.getDriver());
		    actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(doneBTN);
				driver.element().click(plusBtn);
				ReportManager.LogResult("micPass","Click on Plus Button","Plus Button Clicked Successfully");
				driver.element().click(gotoARC);
				ReportManager.LogResult("micPass","Click on Redirect to Alrajhi capital Button","Redirect to Alrajhi capital Button Clicked Successfully");
				Thread.sleep(10000);
			}else {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on WithDraw Amount");
			}
			
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
