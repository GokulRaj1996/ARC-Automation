package Pages.UPM.OldPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class Subscribe_LocalMarket {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public Subscribe_LocalMarket(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	public static final By SaudiMarketLInk = By.id("com.alrajhicapital:id/sm_pill") ;
	public static final By subscribeButton = By.xpath("//android.widget.TextView[@text=\"Pending\"]") ;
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
    public static final By internatinalMarket_Link = By.id("com.alrajhicapital:id/ib_pill");
    public void SubscribeLocalMarket() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		//driver.element().touch().swipeElementIntoView(scrollV, internatinalMarket_Link, SwipeDirection.UP);
    		driver.element().touch().swipeElementIntoView(scrollH, SaudiMarketLInk, SwipeDirection.LEFT);
    		driver.element().click(SaudiMarketLInk);
			ReportManager.LogResult("micPass","Click on Saudi Market Link","Saudi Market Link Clicked Successfully");
			driver.element().touch().swipeElementIntoView("Pending");			
			Boolean elementstus=driver.element().isElementDisplayed(subscribeButton);			
			if (elementstus == true) {
				ReportManager.LogResult("micPass", "Check if Saudi Market is Auto Subscribed or not", "Saudi Market is Auto Subscribed");						
				
			}else {
				ReportManager.LogResult("micFail", "Check if Saudi Market is Auto Subscribed or not", "Saudi Market is not Auto Subscribed");
			}
			
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","ARB_Saudi_Onboarding","Error on ARB_Saudi_Onboarding: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
