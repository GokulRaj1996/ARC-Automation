package Pages.Superapp.IOS;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class SuperAppLogin {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public SuperAppLogin(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	//public static final By set_Env = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/text_press' and @text='SIT']") ;
public static final By set_Env= AppiumBy.accessibilityId("com.alrajhicapital:id/login_environment_sit");
	public static final By btnLanguage = AppiumBy.accessibilityId("com.alrajhicapital:id/login_language_button");
    public static final By select_Language = By.xpath("//android.widget.TextView[@text='English']");
    public static final By USERNAME_TXT= AppiumBy.accessibilityId("com.alrajhicapital:id/login_username_input");
    public static final By PASSWORD_TXT= AppiumBy.accessibilityId("com.alrajhicapital:id/login_password_input");
    public static final By LOGIN_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/login_login_button");
    public static final By burderMenu= AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    public static final By skipButton= AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    public static final By takeTourBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/takeTour");
    public static final By hideMarketStatus = AppiumBy.accessibilityId("com.alrajhicapital:id/market_status_toggle");

    public void appLogin(String username,String password) {


    	try {
    		ReportManager = new ReportManager(driver);
//			driver.alert().dismissAlert();

    		ReportManager.LogResult("micPass","Open the AlRajhi Capital App","AlRajhi Capital App Opened Successfully"); 
//			driver.element().waitToBeReady(set_Env).click(set_Env);
			Thread.sleep(3000);
			if (driver.element().isElementDisplayed(set_Env) && driver.element().isElementClickable(set_Env)){
				if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
					driver.element().touch().tap(set_Env);
					ReportManager.LogResult("micPass","Select the Env as SIT","SIT Env Selected Successfully"); 
				}
			}
			else {
				Thread.sleep(30000);
				if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
					driver.element().touch().tap(set_Env);
					ReportManager.LogResult("micPass","Select the Env as SIT","SIT Env Selected Successfully"); 
				}
				
			}
			
			 
			Thread.sleep(10000);
			boolean elementStatus;
			try {
				driver.element().isElementDisplayed(btnLanguage);
				elementStatus=driver.getDriver().findElement(select_Language).isDisplayed();
			} catch (Exception e) {
				// TODO: handle exception
				elementStatus=false;
			}
			if (elementStatus) {
				driver.element().click(select_Language);
				Thread.sleep(5000);
//				if (driver.element().isElementDisplayed(select_Language) && driver.element().isElementClickable(select_Language)){
//				}
//				else {
//					Thread.sleep(30000);
//					driver.element().waitToBeReady(select_Language).touch().tap(select_Language);
//				}
				ReportManager.LogResult("micPass","Select the language as English","English Selected as App Language");
			}

			driver.element().type(USERNAME_TXT, username);
			ReportManager.LogResult("micPass","Enter the User Name","UserName Entered Successfully");
			driver.element().type(PASSWORD_TXT, password);
			driver.element().touch().hideNativeKeyboard();
			ReportManager.LogResult("micPass","Enter the Password","Password Entered Successfully");
			try {
				elementStatus=driver.getDriver().findElement(hideMarketStatus).isDisplayed();
			} catch (Exception e) {
				elementStatus=false;
			}
			if (elementStatus) {
				if (BaseTest.AppEnv.equalsIgnoreCase("SIT")) {
				driver.element().click(hideMarketStatus);
				}
			}
			driver.element().click(LOGIN_BTN);
			ReportManager.LogResult("micPass","Click on Login Button","Login Button Clicked");
			if (BaseTest.AppEnv.equalsIgnoreCase("PROD")) {
//				Thread.sleep(20000);
				Actions actions = new Actions(driver.getDriver());
			    actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();
			}

//			if (driver.element().isElementDisplayed(skipButton) && driver.element().isElementClickable(skipButton)){
//				driver.element().waitToBeReady(skipButton).touch().tap(skipButton);
//			}
//			else {
//				Thread.sleep(30000);
//				//driver.element().waitToBeReady(skipButton).touch().tap(skipButton);
//				ReportManager.clickSkip();
//			}

			//Report.ReportManager.clickSkip();
		/*	try{
				//(driver.element().isElementDisplayed(skipButton) && driver.element().isElementClickable(skipButton));
				driver.element().waitToBeReady(skipButton).touch().tap(skipButton);
			}
			catch(Exception e) {
				//Thread.sleep(30000);
				//driver.element().waitToBeReady(skipButton).touch().tap(skipButton);
				System.out.println("Skip button is not available in the latest sprint");
			}*/

//			driver.element().waitToBeReady(burderMenu);
			Thread.sleep(10000);
			ReportManager.clickOk();
			ReportManager.clickSkip();
			ReportManager.clickOk();
			ReportManager.LogResult("micPass","Verify Home Page","Home Page Loaded Successfully");
			BaseTest.executionStatus="Success";
    	} catch (Exception e) {
			ReportManager.LogResult("micFail","Login to App","Error on Login: /n"+e.getMessage());
			e.printStackTrace();
		}
    }
}
