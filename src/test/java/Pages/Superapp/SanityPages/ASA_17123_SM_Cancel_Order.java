package Pages.Superapp.SanityPages;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_17123_SM_Cancel_Order {
	
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_17123_SM_Cancel_Order(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public static final By order=By.id("com.alrajhicapital:id/homepage_tab_3");
	public static final By skip=By.id("com.alrajhicapital:id/skip");
	public static final By cancel_icon=By.id("com.alrajhicapital:id/sm_orders_order_card_3_bin");
	public static final By confirm_button=By.id("com.alrajhicapital:id/btn_confirm");
	public static final By ok_button=By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
	
	
	
	public void cancel_order()
	{
		try
		{
			 ReportManager=new ReportManager(driver);
			driver.element().click(order);
			ReportManager.LogResult("micPass","Order","Order is clicked");
			ReportManager.clickSkip();
			driver.element().click(cancel_icon);
			ReportManager.LogResult("micPass","cancell icon", "cancel icon is clicked");
			driver.element().click(confirm_button);
			ReportManager.LogResult("micPass","confirm button","confirm button is clicked");
			driver.element().isElementDisplayed(ok_button);
			ReportManager.LogResult("micPass","Ok Button","Ok Button is displayed");
			BaseTest.executionStatus="Success";
		}
		
		catch (Exception e)
		{
			ReportManager.LogResult("micFail", "Cancel Order", "Error in Cancel Order\n" +e.getMessage());
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	

}
