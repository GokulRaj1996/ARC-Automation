package Pages.Superapp.SanityPages;

import Helper.utils;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

import java.time.Duration;

public class ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view {

	public SHAFT.GUI.WebDriver driver;
	public ASA_16403_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_IOS_view(
			SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	public static final By discover_icon=AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_4");//new element
	public static final By got_it=AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
	public static final By settings = AppiumBy.accessibilityId("com.alrajhicapital:id/discover_settings");
	public static final By portfolio_preferences_text = AppiumBy.accessibilityId("com.alrajhicapital:id/settings_accordions_0_2");
    public static final By secondaryPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_preferences_preferred_portfolio_radio_1");
    public static final By primaryPortfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_preferences_preferred_portfolio_radio_0");
//	public static final By save = By.id("com.alrajhicapital:id/portfolio_preferences_save_button");
	public static final By save = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_preferences_save_button_0");
	public static final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");
	public static final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
	public static final By saudiProduct=AppiumBy.accessibilityId("com.alrajhicapital:id/prefered_product_0");



	public void saudi_market_saved_prefered_portfolio() {
		try {

			new TopBar(driver).clickOnProfileIcon();
			Report.ReportManager.LogResult("micPass", "click on profile icon", "icon is clicked");
			ReportManager.clickGotit();
			driver.element().verifyThat(portfolio_preferences_text).exists().perform();
			driver.element().click(portfolio_preferences_text);
			ReportManager.LogResult("micPass", "portfolio preference text", "portfolio preference is clicked");
			driver.element().verifyThat(saudiProduct).exists().perform();
			driver.touch().tap(saudiProduct);
			driver.element().verifyThat(secondaryPortfolio).exists().perform();
			driver.element().click(secondaryPortfolio);
			if(!driver.getDriver().findElement(save).isEnabled()){
				driver.element().click(primaryPortfolio);
			}
			ReportManager.LogResult("micPass", "portfolio", "portfolio is Selected");
			driver.element().click(save); 
			ReportManager.LogResult("micPass", "save", "Save Button is Clicked ");
			driver.element().verifyThat(successTxt).text().isEqualTo("Portfolio preferences saved successfully");
			driver.element().verifyThat(doneBtn).exists().perform();
			driver.touch().tap(doneBtn);
			ReportManager.LogResult("micPass", "verify on update preferences", "verified");
			new TopBar(driver).clickOnBackBtn();
			new Footer(driver).clickOnHome();
		} catch (Exception e) {
			ReportManager.LogResult("micFail",
					"Check If the user saves a preferred portfolio the appremembers this choice for future sessions",
					"error in Saves prefered portfolio /n" + e.getMessage());
			e.printStackTrace();
		}

	}

}
