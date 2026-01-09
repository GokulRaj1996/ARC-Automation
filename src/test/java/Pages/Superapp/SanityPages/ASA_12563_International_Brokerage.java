package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_12563_International_Brokerage {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_12563_International_Brokerage(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}

	public static final By portfolios = By.id("com.alrajhicapital:id/homepage_tab_1");
	public static final By International_Brokerage_tab = By.id("com.alrajhicapital:id/main_portfolios_screen_portfolios_type_pill_3");
	public static final By portfolio_name = By.xpath("//android.widget.TextView[@text=\"Portfolio Name\"]");
	public static final By market_value = By.xpath("//android.widget.TextView[@text=\"Market Value\"]");
	public static final By gain_loss = By.xpath("//android.widget.TextView[@text=\"Gain/Loss\"]");
	public static final By performance_percentage = By.xpath("//android.widget.TextView[@text=\"Performance %\"]");
	public static final By burderMenu=By.xpath("//android.widget.TextView[@text='']");
	public static final By homeLink = By.xpath("//android.widget.TextView[@text='Home']");
	

	public void internationalBrok() {
		try {
            ReportManager=new ReportManager(driver);
			driver.element().click(portfolios);
			ReportManager.LogResult("micPass", "Portfolios", "Portfolios is Clicked");
			driver.element().click(International_Brokerage_tab);
			ReportManager.LogResult("micPass", "International Brokerage", "International Brokerage is Clicked");
			driver.element().isElementDisplayed(portfolio_name);
			ReportManager.LogResult("micPass", "portfolio_name", "portfolio_name is Displayed");
			driver.element().isElementDisplayed(market_value);
			ReportManager.LogResult("micPass", "market_value", "market_value is Displayed");
			driver.element().isElementDisplayed(gain_loss);
			ReportManager.LogResult("micPass", "gain_loss", "gain_loss is Displayed");
			driver.element().isElementDisplayed(performance_percentage);
			ReportManager.LogResult("micPass", "performance_percentage", "performance % is Displayed");
			BaseTest.executionStatus="Success";
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "International Brokerage", "error in page /n" + e.getMessage());
			e.printStackTrace();
		}
	}
}
