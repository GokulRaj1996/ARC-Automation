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

public class ASA_9997_Settings_Change_Password_IOS {
	public SHAFT.GUI.WebDriver driver;
	 ReportManager ReportManager;
	public ASA_9997_Settings_Change_Password_IOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By burderMenu=By.xpath("//XCUIElementTypeButton[@name=\"com.alrajhicapital:id/homepage_tab_0\"]");
    public static final By settingsLink = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/main_drawer_navigation_item_2\"]");
    public static final By passwordlink=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/settings_accordions_0_1\"]");
    public static final By oldPassword=By.xpath("//XCUIElementTypeOther[@name=\"Old Password\"]");
    public static final By newpassword=By.xpath("(//XCUIElementTypeOther[@name=\"Password\"])[2]");
    public static final By confirmpassword=By.xpath("//XCUIElementTypeOther[@name=\"Confirm Password\"]");
    public static final By saveBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/password_screen_save_button\"]");
    public static final By confirmBTN=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/password_change_sheet_confirm_button\"]");
    public static final By doneBTN=By.xpath("//XCUIElementTypeOther[@name=\"Done\"]");
    public static final By View1=By.xpath("(//XCUIElementTypeStaticText[@name=\"\"])[1]");
    public static final By View2=By.xpath("(//XCUIElementTypeStaticText[@name=\"\"])[2]");
    public static final By View3=By.xpath("(//XCUIElementTypeStaticText[@name=\"\"])[3]");
    public void changePassword() {
    	
    	try {
    		ReportManager=new ReportManager(driver);
    		new TouchAction((PerformsTouchActions) driver.getDriver())				
			.tap(PointOption.point(386, 85))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
			.tap(PointOption.point(386, 85))
			.perform();
			//driver.element().click(burderMenu);
			ReportManager.LogResult("micPass","Click on BurgerMenu","BurgerMenu Clicked Sucessfully");  
			driver.element().click(settingsLink);
			ReportManager.LogResult("micPass","Click on Settings Link","Settings Link Clicked Sucessfully");
			driver.element().scrollToElement(passwordlink);
			driver.element().click(passwordlink);
			//androidHelperMethods.click(ThemeLink);
			ReportManager.LogResult("micPass","Click on Password Link","Password Link Clicked Sucessfully");
			driver.element().click(oldPassword);
			driver.element().typeAppend(oldPassword, "AAc123123");
			driver.element().click(View1);
			ReportManager.LogResult("micPass","Enter Old Password","Old Password Entered successfully");
			driver.element().click(newpassword);
			driver.element().typeAppend(newpassword, "AAd123123");
			driver.element().click(View2);
			ReportManager.LogResult("micPass","Enter New Password","New Password Entered successfully");
			driver.element().click(confirmpassword);
			driver.element().typeAppend(confirmpassword, "AAd123123");
			driver.element().click(View3);
			ReportManager.LogResult("micPass","Enter Confirm Password","Confirm Password Entered successfully");
			Thread.sleep(50000);
			driver.element().click(saveBTN);
			ReportManager.LogResult("micPass","Click On Save Button","Save Button Clicked successfully");
			driver.element().click(confirmBTN);
			ReportManager.LogResult("micPass","Click On Confirm Button","Confirm Button Clicked successfully");
			driver.element().click(doneBTN);
			ReportManager.LogResult("micPass","Click On Done Button","Done Button Clicked successfully");
			//driver.element().waitToBeReady(burderMenu);
			//ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Change Themes","Error on Change Themes: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
   
}
