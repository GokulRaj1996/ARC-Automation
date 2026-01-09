package Pages.Superapp.SanityPages;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_17591_Check_Notification_tabs_Android {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_17591_Check_Notification_tabs_Android(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
		
	}

	public static final By notification=By.id("com.alrajhicapital:id/app_bar_right_icon_1");
	public static final By all_under_notification=By.id("com.alrajhicapital:id/all");
	public static final By search_field=By.id("com.alrajhicapital:id/saudi_search_bar_input");
	public static final By filter_icon=By.id("com.alrajhicapital:id/app_bar_right_icon_0");
	public static final By filter_notification_text=By.xpath("//android.widget.TextView[@text=\"Filter Notification\"]");
	public static final By notification_type=By.id("com.alrajhicapital:id/notification_type");
	public static final By notification_from=By.id("com.alrajhicapital:id/notification_type_from");
	public static final By notification_to=By.id("com.alrajhicapital:id/notification_type_to");
	public static final By filter_button=By.id("com.alrajhicapital:id/notification_type_filter");
	public static final By clear_filter=By.id("com.alrajhicapital:id/notification_type_clear");
	
	
	public void check_notification()
	{
		
		try
		{
			 ReportManager=new ReportManager(driver);
			 driver.element().click(notification);
			 ReportManager.LogResult("micPass","Notification Icon","Notification Icon is clicked");
			 driver.element().click(all_under_notification);
			 ReportManager.LogResult("micPass","All tab","All Tab is clicked");
			 
			 driver.element().click(search_field);
			 ReportManager.LogResult("micPass","Search Field","Search Field is clicked");
			 
			 driver.element().click(filter_icon);
			 ReportManager.LogResult("micPass","Filter Icon","Filter Icon is clicked");
			 
			 driver.element().isElementDisplayed(filter_notification_text);
			 ReportManager.LogResult("micPass","Filter Notification ","Filter Notification is Displayed");
			 
			 driver.element().isElementDisplayed(notification_type);
			 ReportManager.LogResult("micPass","Notification Type "," Notification Type  is Displayed");
			 
			 driver.element().isElementDisplayed(notification_from);
			 ReportManager.LogResult("micPass","Notification From"," Notification From is Displayed");
			 
			 driver.element().isElementDisplayed(notification_to);
			 ReportManager.LogResult("micPass","Notification To"," Notification To is Displayed");
			 
			 driver.element().isElementDisplayed(filter_button);
			 ReportManager.LogResult("micPass","Filter Button","Filter Button is Displayed");
			
			 driver.element().click(filter_button);
			 ReportManager.LogResult("micPass","Filter Button","Filter Button is Clicked");
		
		     driver.element().click(filter_icon);
		     ReportManager.LogResult("micPass","Filter icon","Filter icon is clicked again");
		     
		     driver.element().click(clear_filter);
		     ReportManager.LogResult("micPass","Clear Filter","Clear Filter is  again");
		     
		     BaseTest.executionStatus="Success";
		}
		
		catch (Exception e) {
			ReportManager.LogResult("micFail", "Check_Notification_tabs", "Error in Check_Notification_tabs\n" +e.getMessage());
			e.printStackTrace();
		}
		
	}
	
	
	
	
	
	
	
}