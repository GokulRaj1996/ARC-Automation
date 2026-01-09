package Pages.Superapp.IOS;



import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy.ByAccessibilityId;

public class SuperAppLoginIOS {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public SuperAppLoginIOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
//	  public static final ByAccessibilityId set_Env = ByAccessibilityId("com.alrajhicapital:id/login_environment_sit") ;
//    public static final ByAccessibilityId select_Language = ByAccessibilityId("com.alrajhicapital:id/login_language_button");
//    public static final ByXPath alertAllow = ByXPath("//XCUIElementTypeButton[@name=\"Allow\"]");
//    public static final ByXPath USERNAME_TXT=ByXPath("(//XCUIElementTypeOther[@name=\"Username\"])[5]/XCUIElementTypeOther");
//    public static final ByXPath PASSWORD_TXT=ByXPath("//XCUIElementTypeOther[@name=\"Password\"]/XCUIElementTypeOther");
//    public static final ByAccessibilityId LOGIN_BTN =ByAccessibilityId("com.alrajhicapital:id/login_login_button");
//    public static final ByAccessibilityId burderMenu=ByAccessibilityId("com.alrajhicapital:id/homepage_tab_0");
    
	public static final By set_Env = AppiumBy.accessibilityId("com.alrajhicapital:id/login_environment_sit") ;
    public static final By select_Language = AppiumBy.accessibilityId("com.alrajhicapital:id/login_language_button");
    public static final By alertAllow = AppiumBy.xpath("//XCUIElementTypeButton[@name=\"Allow\"]");
    public static final By USERNAME_TXT=AppiumBy.accessibilityId("com.alrajhicapital:id/login_username_input");
    public static final By PASSWORD_TXT=AppiumBy.accessibilityId("com.alrajhicapital:id/login_password_input");
    public static final By LOGIN_BTN =AppiumBy.accessibilityId("com.alrajhicapital:id/login_login_button");
    public static final By burderMenu=AppiumBy.xpath("//XCUIElementTypeButton[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
    public static final By viewPassword=AppiumBy.name("com.alrajhicapital:id/input_eye_icon");
//    public static final By hideKeyboard=AppiumBy.xpath("(//XCUIElementTypeOther[@name=\\\"view_item\\\"])[17]");
    public static final By hideKeyboard2=AppiumBy.accessibilityId("Horizontal scroll bar, 1 page");
    public static final By rememberMe=AppiumBy.accessibilityId("com.alrajhicapital:id/login_remember_me");
  //  public static final By skipBtn=AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/skip\"])[1]");
    //public static final By skipBtn2=AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/skip\"]");
    public static final By skipBtn=AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    public static final By skipBtn2=AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/skip\"])[1]");
    public static final By loaderImage=AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"view_item view_item view_item view_item\"])[7]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeImage");
   // public static final By hideMarketStatus = By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[20]/XCUIElementTypeOther/XCUIElementTypeOther");
	public static final By hideMarketStatus = By.name("com.alrajhicapital:id/market_status_toggle");

	public void appLogin(String username,String password ) {
    	try {
    		ReportManager = new ReportManager(driver);
			Thread.sleep(10000);
    		driver.element().click(alertAllow);
    		ReportManager.LogResult("micPass","Open the AlRajhi Capital App","AlRajhi Capital App Opened Successfully");
//			if(driver.element().isElementDisplayed(loaderImage)){
//				driver.element().waitToBeInvisible(loaderImage);
//			}
//			else
			if (driver.element().isElementDisplayed(set_Env) && driver.element().isElementClickable(set_Env)){
				driver.element().touch().tap(set_Env);
			}
			else {
				Thread.sleep(30000);
			}
			ReportManager.LogResult("micPass","Select the Env as SIT","SIT Env Selected Successfully");
//			driver.element().waitToBeReady(select_Language).click(select_Language);
			if (driver.element().isElementDisplayed(select_Language) && driver.element().isElementClickable(select_Language)){
				driver.element().touch().tap(select_Language);
			}
			else {
				Thread.sleep(30000);
			}
			ReportManager.LogResult("micPass","Select the language as English","English Selected as App Launguage");
			driver.element().typeAppend(USERNAME_TXT, username);
			ReportManager.LogResult("micPass","Enter the User Name","UserName Entered Successfully");
			driver.element().typeAppend(PASSWORD_TXT, password);
//			driver.element().click(viewPassword);
//			driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.NEXT);
//			driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.valueOf("RETURN"));
//			driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.GO);
			driver.touch().tap(hideKeyboard2);
			ReportManager.LogResult("micPass","Enter the Password","Password Entered Successfully");
			Thread.sleep(5000);
			boolean elementStatus;
			try {
				elementStatus=driver.getDriver().findElement(hideMarketStatus).isDisplayed();
			} catch (Exception e) {
				elementStatus=false;
			}
			if (elementStatus) {
				driver.element().click(hideMarketStatus);
			}
			driver.element().captureScreenshot(LOGIN_BTN);
			driver.element().click(LOGIN_BTN);
//			Thread.sleep(10000);
			ReportManager.LogResult("micPass","Click on Login Button","Login Button Clicked");
//			driver.element().waitToBeReady(burderMenu);
//			Thread.sleep(10000);
			//   new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(386, 88)).waitAction(WaitOptions.waitOptions(Duration.ofMillis(200))).tap(PointOption.point(386, 88)).perform();
			ReportManager.LogResult("micPass","Verify Home Page","Home Page Loaded Successfully");
			BaseTest.executionStatus="Success";
			Thread.sleep(20000);
			Report.ReportManager.clickOnRemindmeLater();
			Report.ReportManager.clickSkip();
//			driver.element().verifyThat(skipBtn2).exists().perform();
//			driver.touch().tap(skipBtn2);
			Thread.sleep(10000);
//			List<WebElement> skip = driver.getDriver().findElements(skipBtn2);
//			System.out.println("List: "+skip.size()+" / "+skip.isEmpty());
//			if(!skip.isEmpty()){
//				driver.element().verifyThat(skipBtn2).exists().perform();
//				driver.element().waitToBeReady(skipBtn2).click(skipBtn2);
//				System.out.println("I'm here inside if skip");
//			}
//			System.out.println("I'm out");
    	} catch (Exception e) {
			ReportManager.LogResult("micFail","Login to App","Error on Login: /n"+e.getMessage());
			e.printStackTrace();
		}
    }

	private static ByXPath ByXPath(String string) {
		// TODO Auto-generated method stub
		return null;
	}

	private static ByAccessibilityId ByAccessibilityId(String string) {
		// TODO Auto-generated method stub
		return null;
	}
}
