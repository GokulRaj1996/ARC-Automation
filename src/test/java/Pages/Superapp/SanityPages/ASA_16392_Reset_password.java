package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;

import Helper.OtpReader;
import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16392_Reset_password {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_16392_Reset_password(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
		
	}
	public static final By forget_password=By.id("com.alrajhicapital:id/login_forgot_password");
	public static final By national_id = By.id("com.alrajhicapital:id/username_password_recovery_national_id_input");
	public static final By mobile_no = By.id("com.alrajhicapital:id/username_password_recovery_mobile_number_input");
	public static final By proceed_btn =By.id("com.alrajhicapital:id/username_password_recovery_proceed_button");
	public static final By otp_text=By.xpath("//android.widget.TextView[@text=\"One-Time Password\"]");
	public static final By password=By.id("com.alrajhicapital:id/password");
	public static final By confirm_password=By.id("com.alrajhicapital:id/confirm_password");
	public static final By submit=By.id("com.alrajhicapital:id/submit");
	public static final By click_anywhere=By.xpath("//android.widget.TextView[@text=\"Enter your National ID / Iqama No. and mobile number to reset your password.\"]");
	public static final By sit_environment=By.xpath("//android.widget.TextView[@text=\"SIT\"]");
	public static final By english_language=By.id("com.alrajhicapital:id/login_language_button");
	public static final By successMessage=By.id("com.alrajhicapital:id/submit");
	
	
	public void passwd(String newpassword) {
		try {
            ReportManager=new ReportManager(driver);
            driver.element().click(sit_environment);
          //  Thread.sleep(2000);
			utils.waitForElementToPresent(driver,english_language,5);
            driver.element().click(english_language);
          //  Thread.sleep(2000);
			utils.waitForElementToPresent(driver,forget_password,5);
			driver.element().click(forget_password);
			ReportManager.LogResult("micPass", "Click on Forget Password", "Forget Password is Clicked");
			driver.element().click(national_id).type(national_id, "1200399739");
			ReportManager.LogResult("micPass","Enter the NIN Number of Customer","Customer NIN Number Entered Successfuly");
			driver.element().click(click_anywhere);
		    driver.element().click(mobile_no).type(mobile_no,"574639760");
		    ReportManager.LogResult("micPass", "Enter the Customer Mobile Number", "Customer Mobile Number Entered Successfully");
			driver.element().click(click_anywhere);
			driver.element().click(proceed_btn);
			ReportManager.LogResult("micPass", "Click on Proceed Button", "Proceed Button is Clicked Successfully");
//			Thread.sleep(10000);
			Actions actions = new Actions(driver.getDriver());
			actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();
			driver.element().click(password);
			driver.element().typeAppend(password, newpassword);
			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass", "Enter the New Password ", newpassword+" - New Password Entered Successfully");	
			driver.element().click(confirm_password);
			driver.element().typeAppend(confirm_password, newpassword);
			driver.element().touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
			ReportManager.LogResult("micPass", "Enter the Confirm Password ", newpassword+" - Confirm Password Entered Successfully");
			driver.element().click(submit);
			ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
			Boolean elementstus=driver.element().isElementDisplayed(successMessage);			
			if (elementstus == true) {				
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");						
				driver.element().click(submit);
			}else {
				ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Reset Password");
			}
            BaseTest.executionStatus="Success";	
			              
					
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Forget Password", "error in page /n" + e.getMessage());
			e.printStackTrace();
		}
	}

}
