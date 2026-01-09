package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;

public class ASA_13042_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_the_appremembers_this_choice_for_future_sessions {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;

	public ASA_13042_Saudi_Markets_Check_If_the_user_saves_a_preferred_portfolio_the_appremembers_this_choice_for_future_sessions(
			SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	public static final By discover_icon=By.xpath("//android.widget.TextView[@text=\"Discover\"]");//new element
	public static final By got_it=By.id("com.alrajhicapital:id/Got_it");
	//public static final By burgerMenu = By.xpath("//android.widget.TextView[@text='']");
	public static final By settings = By.xpath("//android.widget.TextView[@text=\"Settings\"]");
	public static final By portfolio_preferences_text = By.xpath("//android.widget.TextView[@text=\"Portfolio Preferences\"]");
    public static final By portfolio = By.id("com.alrajhicapital:id/portfolio_preferences_preferred_portfolio_radio_0");
	public static final By save = By.xpath("//android.widget.TextView[@text=\"Save\"]");
	public static final By backarrow_1=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By backarrow_2=By.id("com.alrajhicapital:id/app_bar_back_button");
	public static final By logout=By.xpath("//android.widget.TextView[@text=\"Logout\"]");


	public void saudi_market_saved_prefered_portfolio() {
		try {
			ReportManager = new ReportManager(driver);
			driver.element().click(discover_icon);
			ReportManager.LogResult("micPass", "Discover icon", "Discover icon is Clicked");
			driver.element().click(got_it);

			new ASA_17595_SuperApp_LiteMode(driver)
					.click_ProfileIcon()
							.click_GotItBtn();
			ReportManager.LogResult("micpass", "setting text", "Setting is Clicked");
			driver.element().click(portfolio_preferences_text);
			ReportManager.LogResult("micpass", "portfolio preference text", "portfolio preference is clicked");
			driver.element().click(portfolio);
			ReportManager.LogResult("micpass", "portfolio", "portfolio is Selected");
			driver.element().click(save); 
			ReportManager.LogResult("micpass", "save", "Save Button is Clicked ");

		} catch (Exception e) {
			ReportManager.LogResult("micFail",
					"Check If the user saves a preferred portfolio the appremembers this choice for future sessions",
					"error in Saves prefered portfolio /n" + e.getMessage());
			e.printStackTrace();
		}
	}

}
