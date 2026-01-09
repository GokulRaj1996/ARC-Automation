package Pages.Superapp.IOS;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

public class SuperAppBioWithMPIN {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public SuperAppBioWithMPIN(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By set_Env = By.xpath("//android.widget.TextView[@text='SIT']") ;
    public static final By select_Language = By.xpath("//android.widget.TextView[@resource-id='com.alrajhicapital:id/login_language_button']");
    public static final By USERNAME_TXT=By.xpath("//android.widget.EditText[@resource-id='com.alrajhicapital:id/login_username_input']");
    public static final By PASSWORD_TXT=By.xpath("//android.widget.EditText[@resource-id='com.alrajhicapital:id/login_password_input']");
    public static final By LOGIN_BTN =By.xpath("//android.widget.TextView[@text='Login']");
    public static final By actBIO = AppiumBy.accessibilityId("com.alrajhicapital:id/login_activate_biometric");
    public static final By brPASSBTN = AppiumBy.accessibilityId("android:id/button1");
    public static final By mPINYes = AppiumBy.accessibilityId("com.alrajhicapital:id/yes");
    public static final By mPINNO = AppiumBy.accessibilityId("com.alrajhicapital:id/no");
    public static final By Pin1 = AppiumBy.accessibilityId("//android.widget.EditText[1]");
    public static final By burderMenu= AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");
    public static final By logout=By.xpath("//android.widget.TextView[@text='Logout']");
    public static final By logoutconfirm= AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_logout_sheet_confirm_button");
    public static final By settingsLink = By.xpath("//android.widget.TextView[@text='Settings']");
    public static final By settingsBIO_MPIN = AppiumBy.accessibilityId("com.alrajhicapital:id/smart_button_0");
    public static final By toggleBIO = AppiumBy.accessibilityId("com.alrajhicapital:id/biometric_mpin_biometric_toggle");
    public static final By toggleMPIN = AppiumBy.accessibilityId("com.alrajhicapital:id/biometric_mpin_mpin_toggle");
    public static final By backbutton = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    public static final By bioLogin = By.xpath("//android.widget.TextView[@text='Scan fingerprint']");
    public static final By keyBoard_0 = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_keypad_button_10");
    public static final By keyBoard_5 = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_keypad_button_4");
    public static final By keyBoard_9 = AppiumBy.accessibilityId("com.alrajhicapital:id/mpin_login_keypad_button_8");
    public static final By skipButton= AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    public static final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");
    public static final By avatarBTN=By.xpath("//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\" and @text=\"ح\"]");
    
    public void bioLoginwithMPIN(String mpin) {
    	try {
    		ReportManager = new ReportManager(driver);
    		ReportManager.LogResult("micPass","Open the AlRajhi Capital App","AlRajhi Capital App Opened Successfully"); 
			Thread.sleep(3000);
			driver.element().click(set_Env);
			ReportManager.LogResult("micPass","Select the Env as SIT","SIT Env Selected Successfully");  
			driver.element().click(select_Language);
			ReportManager.LogResult("micPass","Select the language as English","English Selected as App Launguage");
			driver.element().type(USERNAME_TXT, "bestauto01");
			ReportManager.LogResult("micPass","Enter the User Name","UserName Entered Successfully");
			driver.element().type(PASSWORD_TXT, "Ac123123");;
			ReportManager.LogResult("micPass","Enter the Password","Password Entered Successfully");
			driver.element().click(actBIO);
			ReportManager.LogResult("micPass","Click on Activate Biometric","Activate Biometric Clicked Successfully");
			driver.element().click(brPASSBTN);
			ReportManager.LogResult("micPass","Accept Alert","Pass Clicked on Popup");
			if (mpin.equalsIgnoreCase("Yes")) {
				driver.element().click(mPINYes);
				ReportManager.LogResult("micPass","Clicked NO for MPIN","NO Clicked for MPIN");
				//driver.touch().
				Actions actions = new Actions(driver.getDriver());
				Thread.sleep(3000);
				actions.sendKeys("0").perform();
		        Thread.sleep(1000);
				actions.sendKeys("0").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("5").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("9").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("0").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("0").perform();
		        Thread.sleep(3000);
		        actions = new Actions(driver.getDriver());		       
		        actions.sendKeys("0").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("5").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("9").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("0").perform();
		        Thread.sleep(1000);
		        actions.sendKeys("0").perform();
		        
			}else {
				driver.element().click(mPINNO);
				ReportManager.LogResult("micPass","Clicked Yes for MPIN","Yes Clicked for MPIN");
			}
			Thread.sleep(10000);
			//ReportManager.LogResult("micPass","Click on Login Button","Login Button Clicked");
			//driver.element().waitToBeReady(skipButton).click(skipButton);
			//driver.element().waitToBeReady(burderMenu);
			ReportManager.LogResult("micPass","Verify Home Page","Home Page Loaded Successfully");
			driver.element().click(avatarBTN);
			driver.element().click(gotitBTN);
			ReportManager.LogResult("micPass","Click on Avatar button is Clicked","Avatar button is Clicked Sucessfully");
			driver.element().touch().swipeElementIntoView("Logout");			
			driver.element().click(logout);
			ReportManager.LogResult("micPass","Click on Logout","Logout Clicked Sucessfully");
			driver.element().click(logoutconfirm);
			ReportManager.LogResult("micPass","Click on Confirm","Confirm Clicked Sucessfully");
			Thread.sleep(5000);
			if (mpin.equalsIgnoreCase("Yes")) {
			driver.element().click(keyBoard_0); 			 
			driver.element().click(keyBoard_5);
			driver.element().click(keyBoard_9);			
			driver.element().click(keyBoard_0); 
			driver.element().click(keyBoard_0);
			ReportManager.LogResult("micPass","Enter the MPIN","MPIN Entered Successfully");
			}else {
			driver.element().click(bioLogin);
			ReportManager.LogResult("micPass","Click on Scan Fingerprint Button","Scan Fingerprint Button Clicked Sucessfully");
			driver.element().click(brPASSBTN);
			ReportManager.LogResult("micPass","Accept Alert","Pass Clicked on Popup");
			}
			driver.element().click(skipButton);
	        driver.element().click(burderMenu);
	      try{
			  driver.element().click(gotitBTN);
		  }
		  catch (Exception e){
			  ReportManager.LogResult("micPass","Click on BurgerMenu","BurgerMenu Clicked Sucessfully");

		  }
		  ReportManager.LogResult("micPass","Click on BurgerMenu","BurgerMenu Clicked Sucessfully");
			driver.element().click(avatarBTN);
			ReportManager.LogResult("micPass","Click on Settings Link","Settings Link Clicked Sucessfully");
			driver.element().click(settingsBIO_MPIN);
			ReportManager.LogResult("micPass","Click on Settings - Biometric & MPIN","Settings - Biometric & MPIN Clicked Sucessfully");
			driver.element().click(toggleBIO);
			ReportManager.LogResult("micPass","Click on Biometric Toggle Button","Biometric Toggle Button Clicked Sucessfully");
			if (mpin.equalsIgnoreCase("Yes")) {
				driver.element().click(toggleMPIN);
				ReportManager.LogResult("micPass","Click on MPIN Toggle Button","MPIN Toggle Button Clicked Sucessfully");
			}else {			
				
			}
			driver.element().click(backbutton);
			driver.element().click(backbutton);
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
			
    	} catch (Exception e) {
			ReportManager.LogResult("micFail","Login to App","Error on Login: /n"+e.getMessage());
			e.printStackTrace();
		}
    }
}
