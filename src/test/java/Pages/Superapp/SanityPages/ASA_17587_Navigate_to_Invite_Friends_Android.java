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

public class ASA_17587_Navigate_to_Invite_Friends_Android {
	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public ASA_17587_Navigate_to_Invite_Friends_Android(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By skip=By.id("com.alrajhicapital:id/skip");
	public static final By invite_friends=By.id("com.alrajhicapital:id/extras_invite_friends");
	public static final By share=By.id("com.alrajhicapital:id/share");
	public static final By whatsapp=By.xpath("//android.widget.TextView[@text=\"WhatsApp\"]");
	public static final By snap_chat=By.xpath("//android.widget.TextView[@text=\"SnapChat\"]");
	public static final By instagram=By.xpath("//android.widget.TextView[@text=\"Instagram\"]");
	public static final By copy_icon=By.id("com.alrajhicapital:id/c");
	
	public static final By click_any_where=By.id("android:id/contentPanel");
	
	public void Invite_friend()
	{
		
		try {
			 ReportManager=new ReportManager(driver);
			 driver.element().click(discover_icon);
			 ReportManager.LogResult("micPass","Discover","Discover Icon is clicked");
			driver.element().click(got_it);
			driver.element().touch().swipeElementIntoView("Invite Friends");

			
			driver.element().click(invite_friends);
			ReportManager.LogResult("micPass","Invite Friend","Invite Friend is clicked");
			
			driver.element().click(share);
			ReportManager.LogResult("micPass","Share","Share button is clicked");
			
			new TouchAction((PerformsTouchActions) driver.getDriver())			// click on portfolio	
			.tap(PointOption.point(548, 728))
			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10))).perform();
			ReportManager.LogResult("micPass","Clicked any where","Any where is clicked");
			
			driver.element().isElementDisplayed(whatsapp);
			ReportManager.LogResult("micPass","Whatsapp","Whatsapp is Displayed");
			
			driver.element().isElementDisplayed(instagram);
			ReportManager.LogResult("micPass","Instagram","Instagram is Displayed");
			
			driver.element().isElementDisplayed(snap_chat);
			ReportManager.LogResult("micPass","Snap Chat","Snap Chat is Displayed");
			
			driver.element().isElementDisplayed(copy_icon);
			ReportManager.LogResult("micPass","Copy Icon Link","Copy Icon Link is Displayed");
			
			 BaseTest.executionStatus="Success";
			
		}
		catch (Exception e) {
			ReportManager.LogResult("micFail", "Navigate_to_Invite_Friends", "Error in Navigate_to_Invite_Friends\n" +e.getMessage());
			e.printStackTrace();
		}
		
	}
	
	
}
