package Pages.Superapp.SanityPages;

import org.openqa.selenium.By;

import com.google.common.collect.ImmutableMap;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_12564_International_Brokerage {

	public SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;
	public ASA_12564_International_Brokerage(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}
	
	public static final By Hamburger = By.id("com.alrajhicapital:id/app_bar_drawer");
	public static final By International_Brokerage_Functionality = By.id("com.alrajhicapital:id/main_drawer_international_brokerage_toggle");
	public static final By Portfolio = By.id("com.alrajhicapital:id/main_drawer_international_brokerage_accordion_item_6");
	public static final By portfolio_name = By.xpath("//android.widget.TextView[@text=\"Portfolio Name\"]");
	public static final By market_value = By.xpath("//android.widget.TextView[@text=\"Market Value\"]");
	public static final By gain_loss = By.xpath("//android.widget.TextView[@text=\"Gain/Loss\"]");
	public static final By performance_percentage = By.xpath("//android.widget.TextView[@text=\"Performance %\"]");
	public static final By scrollableViewSideMenu = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
	public static final By burderMenu=By.xpath("//android.widget.TextView[@text='']");
	public static final By homeLink = By.xpath("//android.widget.TextView[@text='Home']");
	public static final By SidemenuScroll=By.id("com.alrajhicapital:id/main_drawer_drawer_container");

	public void international_Functionality() {
		try {
			ReportManager=new ReportManager(driver);    
			driver.element().click(Hamburger);
			ReportManager.LogResult("micPass", "Hamburger", "Hamburger is Clicked");
			driver.touch().swipeElementIntoView(SidemenuScroll, International_Brokerage_Functionality, SwipeDirection.DOWN);
			driver.element().click(International_Brokerage_Functionality);
			ReportManager.LogResult("micPass", "International_Brokerage", "International_Brokerage_Text is Clicked");
			//Thread.sleep(2000);
			String eleSelector = "new UiSelector().text(\"Portfolios\")";
			ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
					.put("strategy", "-android uiautomator").put("selector", eleSelector).put("direction", "down")
					.build();
			driver.element().executeNativeMobileCommand("mobile: scroll", imap);
			driver.element().click(Portfolio);
			ReportManager.LogResult("micPass", "Portfolio", "Portfolio is Clicked");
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