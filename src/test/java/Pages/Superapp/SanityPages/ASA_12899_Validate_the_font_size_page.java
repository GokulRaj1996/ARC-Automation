package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_12899_Validate_the_font_size_page {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_12899_Validate_the_font_size_page(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	//public static final By burderMenu=By.id("com.alrajhicapital:id/app_bar_drawer");
	//public static final By take_a_tour_skip=By.id("com.alrajhicapital:id/skip");//new element
	
	public static final By discover_icon=By.xpath("//android.widget.TextView[@text=\"Discover\"]");//new element
	//public static final By settings = By.xpath("//android.widget.TextView[@text=\"Settings\"]"); //same element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	public static final By settings = By.xpath("//android.widget.TextView[@text=\"Settings\"]");
	public static final By font_size = By.xpath("//android.widget.TextView[@text=\"Font Size\"]");
	public static final By small_radio_button = By.xpath("//android.widget.TextView[@text=\"Small\"]");
	public static final By save = By.xpath("//android.widget.TextView[@text=\"Save\"]");
	
	

	public void changefont() { 
		try {
			
            ReportManager=new ReportManager(driver);
			
			driver.element().click(discover_icon);
			ReportManager.LogResult("micPass", "Discover icon", "Discover icon is Clicked");
			driver.element().click(got_it);
			driver.element().click( settings);
			ReportManager.LogResult("micPass", "Settings", "Settings is Clicked");
			 driver.element().touch().swipeElementIntoView("Font Size");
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
