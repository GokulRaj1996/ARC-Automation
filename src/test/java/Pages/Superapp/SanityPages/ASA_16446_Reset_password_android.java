package Pages.Superapp.SanityPages;
import Helper.JsonReaderutils;
import Helper.utils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;


public class ASA_16446_Reset_password_android {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_16446_Reset_password_android(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
	}
	public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By setting=By.id("com.alrajhicapital:id/avatar_press");
	public static final By password_text=By.id("com.alrajhicapital:id/settings_accordions_0_1");
	public static final By old_password_text=By.id("com.alrajhicapital:id/password_screen_old_password");
	public static final By new_password_text=By.id("com.alrajhicapital:id/password_screen_password");
	public static final By confirm_new_password_text=By.id("com.alrajhicapital:id/password_screen_confirm_password");
	public static final By click_any_where=By.id("com.alrajhicapital:id/i");
	public static final By save_button =By.id("com.alrajhicapital:id/password_screen_save_button");
	public static final By confirm_button =By.id("com.alrajhicapital:id/password_change_sheet_confirm_button");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Password']");
	public static final By btnOK=By.xpath("//android.widget.TextView[@text='Ok']");


	public void changepassword_android()
	{
		String scriptname = this.getClass().getSimpleName();
		try
		{
			String randomizedString = RandomStringUtils.randomAlphanumeric(1);
	    	char ranChar = randomizedString.charAt(0);
			ReportManager=new ReportManager(driver);
			ReportManager.CreateResultFile("Forgot_Password",scriptname);
			//Thread.sleep(1000);
			utils.waitForElementToPresent(driver,discover_icon,5);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micPass", "Click on Discover", "Discover is clicked");
			ReportManager.clickGotit();
			//Thread.sleep(1000);
			utils.waitForElementToPresent(driver,setting,5);
			driver.element().click(setting);
			ReportManager.LogResult("micPass","Click on Settings ", "Settings button is clicked");
			ReportManager.clickGotit();
			driver.element().click(password_text);
			ReportManager.LogResult("micPass","Click on Password", "Password is clicked");
			//Thread.sleep(3000);
			utils.waitForElementToPresent(driver,old_password_text,5);
			driver.element().click(old_password_text).typeAppend(old_password_text, JsonReaderutils.getValueByKey("Testdata","old_password_text"));
			ReportManager.LogResult("micPass","Enter the Old Password", "Old Password is typed");
			driver.element().click(new_password_text).typeAppend(new_password_text, "Target@123"+ranChar);
			ReportManager.LogResult("micPass","Enter the New Password", "New Password is entered");
			driver.element().click(confirm_new_password_text).typeAppend(confirm_new_password_text,"Target@123"+ranChar);
			ReportManager.LogResult("micPass","Enter the Confirm Password", "New Password is entered as :"+"Target@123"+ranChar);
			driver.touch().hideNativeKeyboard();
			driver.element().click(save_button);
	    	ReportManager.LogResult("micPass","Save Button ", "Save Button is clicked");
	    	driver.element().click(confirm_button);
			ReportManager.LogResult("micPass","Confirm Button", "Confirm Button is Clicked");
			//Thread.sleep(3000);
			Boolean elementStatus=null;
			try {
				utils.waitForElementToPresent(driver,successMessage,5);
				elementStatus=driver.getDriver().findElement(successMessage).isDisplayed();
			} catch (Exception e) {
				// TODO: handle exception
				elementStatus=false;
			}

			if (elementStatus) {
				ReportManager.LogResult("micPass","Check if Password Changed or Not","Password Changed Successfully");
				BaseTest.executionStatus="Success";
			}else {
				driver.element().click(btnOK);
				ReportManager.LogResult("micFail","Check if Password Changed or Not","Error on Chaingng Password");
				BaseTest.executionStatus="Success";
			}
		}
		catch (Exception e)
		{
			ReportManager.LogResult("micFail", "Validate Password Functionality", "errror in  Validate Password Functionality /n" + e.getMessage());
			e.printStackTrace();


		}
	}
}


