package Pages.Superapp.SanityPages;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_17122_SM_Cancel_Order_android 
{
	
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_17122_SM_Cancel_Order_android(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public static final By order=By.id("com.alrajhicapital:id/homepage_tab_3");
	public static final By skip=By.id("com.alrajhicapital:id/skip");
	public static final By saudi_market=By.id("com.alrajhicapital:id/home_tab_0");
	public static final By cancel_icon=By.id("com.alrajhicapital:id/sm_orders_order_card_0_bin");
	public static final By confirm_button=By.id("com.alrajhicapital:id/btn_confirm");
	public static final By activeTab=By.id("com.alrajhicapital:id/sm_orders_order_pill_1");
	public static final By successMessage=By.xpath("//android.widget.TextView[@text='Failed to delete Order']");			
	public static final By btnOK=By.xpath("//android.widget.TextView[@text='Ok']");
	
	
	public void cancel_order()
	{
		try
		{
			 ReportManager=new ReportManager(driver);
				driver.element().click(order);
				ReportManager.LogResult("micPass","Order","Order is clicked");
				ReportManager.clickSkip();
				Thread.sleep(2000);
				driver.element().click(saudi_market);
				ReportManager.LogResult("micPass","Saudi Market","Saudi Market is clicked");
				Thread.sleep(3000);
				driver.element().click(activeTab);
				ReportManager.LogResult("micPass","Click on Active Tab","Click on Active Tab is clicked");
				driver.element().click(cancel_icon);
				ReportManager.LogResult("micPass","cancell icon", "cancel icon is clicked");
			    driver.element().click(confirm_button);

				Boolean elementStatus=null;
				try {
					elementStatus=driver.getDriver().findElement(successMessage).isDisplayed();					
				} catch (Exception e) {
					// TODO: handle exception
					elementStatus=true;
				}
				
				if (!elementStatus) {
					ReportManager.LogResult("micPass","Check if Order is Cancelled or not","Order Canceled Successfully");
					ReportManager.navigatetoHome();
					BaseTest.executionStatus="Success";
				}else {
					driver.element().click(btnOK);					
					ReportManager.LogResult("micFail","Check if Order is Cancelled or not","Error on Order Cancele");
					ReportManager.navigatetoHome();
					//BaseTest.executionStatus="Success";
				}	
		}
		
		catch (Exception e)
		{
			ReportManager.LogResult("micFail", "Cancel Order", "Error in Cancel Order\n" +e.getMessage());
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	
	

}
