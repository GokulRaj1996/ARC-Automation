package Pages.Superapp.SanityPages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_16397_Setting_Super_App_Font_Size_Validate_the_font_size_page_IOS {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_16397_Setting_Super_App_Font_Size_Validate_the_font_size_page_IOS(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	//public static final By burderMenu=By.id("com.alrajhicapital:id/app_bar_drawer");
	//public static final By take_a_tour_skip=By.id("com.alrajhicapital:id/skip");//new element
	
	public static final By discover_icon= AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");//new element
	//public static final By settings = By.xpath("//android.widget.TextView[@text=\"Settings\"]"); //same element
	public static final By got_it=AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
	public static final By settings = AppiumBy.accessibilityId("com.alrajhicapital:id/discover_settings");
	public static final By font_size = By.name("com.alrajhicapital:id/settings_accordions_1_2");
	public static final By small_radio_button = By.name("com.alrajhicapital:id/font_size_radio_small");
	public static final By save = By.name("com.alrajhicapital:id/font_size_save_button");
	
	

	public void changefont() { 
		try {
			
            ReportManager=new ReportManager(driver);
			
			driver.element().click(discover_icon);
			ReportManager.LogResult("micPass", "Discover icon", "Discover icon is Clicked");
			driver.element().click(got_it);
			driver.element().click( settings);
			ReportManager.LogResult("micPass", "Settings", "Settings is Clicked");
			driver.element().click(got_it);
			// driver.element().touch().swipeElementIntoView("Font Size");
			driver.element().click(font_size);
			ReportManager.LogResult("micPass", "font_size", "font_size is Clciked");
			driver.element().click(small_radio_button);
			ReportManager.LogResult("micPass", "small_radio_button", "small_radio_button is selected");
			driver.element().click(save);
			ReportManager.LogResult("micPass", "save", "save_button is clicked");
			BaseTest.executionStatus="Success";	
					
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Font Size", "error in page /n" + e.getMessage());
			e.printStackTrace();
		}
	}



	
}
