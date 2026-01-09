package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_17570_Functionality_of_Profile_Settings_Android {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	
	public  ASA_17570_Functionality_of_Profile_Settings_Android(SHAFT.GUI.WebDriver driver)
	{
		this.driver=driver;
		 
	}
	public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By skip=By.id("com.alrajhicapital:id/skip");
	public static final By profile=By.id("com.alrajhicapital:id/avatar_press");
	public static final By name_surname=By.xpath("//android.widget.TextView[@text=\"SAUDI GAFOOR GAFOOR NADEG\"]");
	public static final By risk_apetite_level=By.xpath("//android.widget.TextView[@text=\"Risk Appetite Level\"]");
	public static final By mpin=By.id("com.alrajhicapital:id/smart_button_0");
	public static final By face_id=By.id("com.alrajhicapital:id/smart_button_1");
	public static final By language=By.id("com.alrajhicapital:id/smart_button_2");
	public static final By theme=By.id("com.alrajhicapital:id/smart_button_3");
	public static final By lite_mode_on=By.id("com.alrajhicapital:id/lite_mode_toggle");
	public static final By personal_information=By.id("com.alrajhicapital:id/settings_accordions_0_0");
	public static final By password=By.id("com.alrajhicapital:id/settings_accordions_0_1");
	public static final By portfolio_preference=By.id("com.alrajhicapital:id/settings_accordions_0_2");
	public static final By notification=By.id("com.alrajhicapital:id/settings_accordions_0_3");
	public static final By subscription=By.id("com.alrajhicapital:id/settings_accordions_0_4");
	public static final By index_feed_bar=By.id("com.alrajhicapital:id/settings_accordions_1_0");
	public static final By session_time_out=By.id("com.alrajhicapital:id/settings_accordions_1_1");
	public static final By font_size=By.id("com.alrajhicapital:id/settings_accordions_1_2");
	//public static final By rate_us=By.id("com.alrajhicapital:id/settings_accordions_1_3");
	public static final By faq=By.id("com.alrajhicapital:id/settings_accordions_2_0");
	public static final By tutorials=By.id("com.alrajhicapital:id/settings_accordions_2_1");
	public static final By messages_center=By.id("com.alrajhicapital:id/settings_accordions_2_2");
	public static final By contact_us=By.id("com.alrajhicapital:id/settings_accordions_2_3");
	public static final By name_underrelationship=By.id("com.alrajhicapital:id/settings_accordions_3_0");
	public static final By mobile_underrelationship=By.id("com.alrajhicapital:id/settings_accordions_3_1");
	
	public static final By back_button=By.id("com.alrajhicapital:id/app_bar_back_button");
	
	
	public void profile_setting()
	{
		
		try {
			
			 ReportManager=new ReportManager(driver);
			 driver.element().click(profile);
			 ReportManager.LogResult("micPass","Profile","Profile is clicked");
			 ReportManager.clickGotit();
			driver.element().click(risk_apetite_level);
			 ReportManager.LogResult("micPass","Risk Apetite","Risk Apetite is Displayed");
			 driver.element().click(mpin);
			 ReportManager.LogResult("micPass","MPIN","MPIN is clicked");
			utils.waitForElementToPresent(driver,back_button,5);
			// Thread.sleep(1000);
			 driver.element().click(back_button);
			 driver.element().click(face_id);
			 ReportManager.LogResult("micPass","Face Id","Face Id is clicked");
			 //Thread.sleep(1000);
			utils.waitForElementToPresent(driver,back_button,5);
			 driver.element().click(back_button);
			 driver.element().click(language);
			 ReportManager.LogResult("micPass","Language","Language is clicked");
			// Thread.sleep(2000);
			utils.waitForElementToPresent(driver,back_button,5);
			 driver.element().click(back_button);
			 driver.element().click(theme);
			 ReportManager.LogResult("micPass","Theme","Theme is clicked");
			// Thread.sleep(2000);
			utils.waitForElementToPresent(driver,back_button,5);
			 driver.element().click(back_button);
			// Thread.sleep(2000);
			utils.waitForElementToPresent(driver,personal_information,5);
			 driver.element().click(personal_information);
			 ReportManager.LogResult("micPass","Personal Information","Personal Information is clicked");
			 driver.element().click(back_button);
			 driver.element().click(password);
			 ReportManager.LogResult("micPass","Password","Password is clicked");
			 driver.element().click(back_button);
			 driver.element().click(portfolio_preference);
			 ReportManager.LogResult("micPass","Portfolio Preference","Portfolio Preference is clicked");
			// Thread.sleep(2000);
			// driver.element().click(back_button);
			utils.waitForElementToPresent(driver,back_button,5);
			 driver.element().click(back_button);
			 driver.element().click(notification);
			 ReportManager.LogResult("micPass","Notification","Notification is clicked");
			 driver.element().click(back_button);
			 driver.element().scrollToElement(subscription);
			 driver.element().click(subscription);
			 ReportManager.LogResult("micPass","Subscription","Subscription is clicked");
			 driver.element().click(back_button);			 
			 driver.touch().swipeElementIntoView("Index Feed Bar");			 
			 driver.element().click(index_feed_bar);
			 ReportManager.LogResult("micPass","Index Feed Bar","Index Feed bar  is clicked");
			 driver.element().click(back_button);
			 driver.element().scrollToElement(session_time_out);			 
			 driver.element().click(session_time_out);
			 ReportManager.LogResult("micPass","Session Time Out","Session Timeout is clicked");
			 driver.element().click(back_button);
			 driver.element().scrollToElement(font_size);
			 driver.element().click(font_size);
			 ReportManager.LogResult("micPass","Font Size","Font Size is clicked");
			 driver.element().click(back_button);

			utils.waitForElementToPresent(driver,faq,5);
			 driver.element().click(faq);
			 ReportManager.LogResult("micPass","FAQ"," FAQ is clicked");
			 driver.element().click(back_button);
			// Thread.sleep(1000);
			utils.waitForElementToPresent(driver,tutorials,5);
			 driver.element().click(tutorials);
			 ReportManager.LogResult("micPass","Tutorials"," Tutorials is clicked");
			 driver.element().click(back_button);
			 driver.element().click(messages_center);
			 ReportManager.LogResult("micPass","Message Center"," Message center is clicked");
//			 ReportManager.navigatetoHome();
			 BaseTest.executionStatus="Success";
			
					}
		
		catch (Exception e) {
			
			ReportManager.LogResult("micFail", "Profile Setting", "Error in Profile Setting\n" +e.getMessage());
			e.printStackTrace();
			
		}
		
	}
	
	
	
	
	
	
	
	
	
}
