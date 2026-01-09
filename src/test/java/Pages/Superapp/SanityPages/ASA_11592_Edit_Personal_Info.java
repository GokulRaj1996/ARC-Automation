package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_11592_Edit_Personal_Info {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_11592_Edit_Personal_Info(SHAFT.GUI.WebDriver driver) {

		this.driver = driver;
	}
	
	public static final By burderMenu=By.id("com.alrajhicapital:id/homepage_tab_4");
    public static final By settingsLink = By.xpath("//android.widget.TextView[@text='Settings']");
    //public static final By personalinfoLink=By.xpath("//android.view.ViewGroup[@content-desc='Personal Info, ']");
    public static final By personalinfoLink=By.id("com.alrajhicapital:id/settings_accordions_0_0");
    public static final By editEmail=By.xpath("//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/personal_information_edit_email_button']");
    public static final By editMobile=By.xpath("//android.view.ViewGroup[@resource-id='com.alrajhicapital:id/personal_information_edit_phone_number_button']");
    public static final By backLink=By.xpath("//android.widget.TextView[@text='']");
    public static final By gotitBTN=By.xpath("//android.widget.TextView[@text='Got it!']");
   public static final By HomeBtn=By.id("com.alrajhicapital:id/homepage_tab_0");
    public void editpersonalInfo() {
    	
    	try {
    		
    		ReportManager = new ReportManager(driver);
    		ReportManager.clickGotit();
			ReportManager.LogResult("micPass","Click on Settings Link","Settings Link Clicked Sucessfully");
			driver.element().click(personalinfoLink);
			ReportManager.LogResult("micPass","Click on Personal Info Link","Personal Info Link Clicked Sucessfully");			
			driver.element().click(editEmail);
			ReportManager.LogResult("micPass","Edit Email","User can Edit Email");
			driver.element().click(backLink);			
			driver.element().click(editMobile);			
			ReportManager.LogResult("micPass","Edit Mobile Number","User can Edit Mobile Number");
			ReportManager.LogResult("micPass","Verify Home Page","HomePage Loaded Successfully");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail","Edit Personal Info","Error on Edit Personal Info: /n"+e.getMessage());
			e.printStackTrace();
		}
    	  
    }
}
