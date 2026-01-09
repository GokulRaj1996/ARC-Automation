package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16424_Ehsan_Quick_Donation {

	SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;

	public ASA_16424_Ehsan_Quick_Donation(SHAFT.GUI.WebDriver driver)
	{
		this.driver = driver;
	}

		
			public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element
			public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
			//public static final By burgerMenu = By.xpath("//android.widget.TextView[@text='']");
			
			public static final By donation=By.xpath("//android.widget.TextView[@text=\"Donations\"]");		
			public static final By ehsan_donation_text=By.id("com.alrajhicapital:id/pressable_item");
			public static final By select_donation_domain_drop_down=By.id("com.alrajhicapital:id/ehsan_donation_input");
			public static final By mosque_care_quick_donation=By.id("com.alrajhicapital:id/if_share_download_option_4");
			//(//XCUIElementTypeOther[@name="com.alrajhicapital:id/-"])[5]
	      //  public static final By proceed_button=By.id("com.alrajhicapital:id/proceed");
			public static final By amount_choosen=By.id("com.alrajhicapital:id/ehsan_dontaion_option_0");
			public static final By donate_button=By.id("com.alrajhicapital:id/donate");
			public static final By confirm_button=By.id("com.alrajhicapital:id/btn_confirm");
	
	
			
			
	
	public void ehsan_quick_donation() {
		
		try
		{
			ReportManager=new ReportManager(driver);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micPass", "discover_icon", "discover_icon is clicked");
			driver.element().click(got_it);
			//Thread.sleep(5000);
//			driver.element().click(burgerMenu);
//			ReportManager.LogResult("micpass", "Burger Menu", "Burger Menu is clicked");
			utils.waitForElementToPresent(driver,donation,5);
			driver.element().click(donation);
			ReportManager.LogResult("micPass","Donation", "Donation is Clicked");
		//	Thread.sleep(3000);
			utils.waitForElementToPresent(driver,ehsan_donation_text,5);
			driver.element().click(ehsan_donation_text);
			ReportManager.LogResult("micPass", "ehsan donation text", "ehsan donation is clicked");
			//Thread.sleep(5000);
			utils.waitForElementToPresent(driver,select_donation_domain_drop_down,5);
			driver.element().click(select_donation_domain_drop_down);
			ReportManager.LogResult("micPass", "select donation domain", "Donation domain is selected");
			//Thread.sleep(2000);
//			String s =driver.element().getAttribute(select_donation_domain_drop_down, "Waqf");
//			System.out.println(s);
			utils.waitForElementToPresent(driver,mosque_care_quick_donation,5);
			driver.element().click(mosque_care_quick_donation);
			ReportManager.LogResult("micPass", "mosque_care_quick_donation", "mosque_care_quick_donation is selected");
		   // driver.element().click(proceed_button);
			//ReportManager.LogResult("micpass", "proceed_button", "proceed button is clicked");
      		driver.element().click(amount_choosen);
      		//driver.element().click(custom_amount).type(custom_amount, "10");
			ReportManager.LogResult("micPass", "amount", "Amount is Selected");
		//	Thread.sleep(3000);
////			driver.element().type(custom_amount, "10");
//			ReportManager.LogResult("micpass", "custom amount", "custom amount is typed");
			utils.waitForElementToPresent(driver,donate_button,5);
			driver.element().click(donate_button);
			ReportManager.LogResult("micPass", "Donate", "Donate button is clicked");
			driver.element().click(confirm_button);
			ReportManager.LogResult("micPass", "Confirm Button", "Confirm button is clicked");
			BaseTest.executionStatus="Success";
		}
		catch (Exception e) {
			ReportManager.LogResult("micFail", "Ehsan Quick Donation from SuperApp", "Error in EhsanQuick Donation from superApp \n" +e.getMessage());
			e.printStackTrace();
		}

	}

}
