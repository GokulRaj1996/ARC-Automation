package Pages.Superapp.SanityPages;

import Helper.utils;
import com.shaft.driver.SHAFT;
import Report.ReportManager;
import Tests.BaseTest;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class ASA_16353_IB_StockList_Functionality {
	public static SHAFT.GUI.WebDriver driver;
	ReportManager ReportManager;

	public ASA_16353_IB_StockList_Functionality(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}

	public static final By tradeBtn = By
			.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");
	public static final By tradeGlobal = By.xpath("//android.view.ViewGroup[@text='Trade Global']");
	public static final By symbol = By.xpath("//android.widget.TextView[@text='Symbol']");
	public static final By name = AppiumBy.accessibilityId("Name");
	public static final By bidOrAsk = By.xpath("//android.widget.TextView[@text='Bid/Ask']");
	public static final By bidOrAskQty = AppiumBy.accessibilityId("Bid/Ask Qty");;
	public static final By lastPrice = AppiumBy.accessibilityId("Last Price");
	public static final By volume = AppiumBy.accessibilityId("Volume");
	public static final By performance = AppiumBy.accessibilityId("Performance");
	public static final By burderMenu = By.id("com.alrajhicapital:id/home_trade_button");
	public static final By skipBtn = By.id("com.alrajhicapital:id/sheet_skip_button_2");

	public void verifyIBStockListFunctionality() throws Exception {

		try {
			ReportManager = new ReportManager(driver);
			Random rand = new Random();
			int RN = rand.nextInt(99);
			try {
				driver.element().click(burderMenu);
			} catch (Exception e) {
				System.out.println("InsideCatch");
				new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(577, 1734))
						.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10))).perform();
				//Thread.sleep(2000);
				ReportManager.clickSkip();
				driver.element().click(burderMenu);
			}
			Thread.sleep(2000);
			// driver.element().click(tradeGlobal);
			new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(562, 1730))
					.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10))).tap(PointOption.point(562, 1730))
					.perform();
			//Thread.sleep(2000);
			ReportManager.clickSkip();
			ReportManager.LogResult("micPass", "Click on Trade Global button ",
					"Trade Global Button Clicked Successfully");


			/*
			 * boolean element1 = driver.element().isElementDisplayed(symbol); if (element1
			 * == true) { ReportManager.LogResult("micPass",
			 * "Check if symbol is Displayed or Not", "symbol is Displayed Successfully"); }
			 * else { ReportManager.LogResult("micPass",
			 * "Check if symbol is Displayed or Not", "Error on symbol"); }
			 */
          //  Thread.sleep(2000);
			utils.waitForElementToPresent(driver,name,5);
			boolean element2 = driver.element().isElementDisplayed(name);
			if (element2 == true) {
				ReportManager.LogResult("micPass", "Check if name is Displayed or Not",
						"name is Displayed Successfully");
			} else {
				ReportManager.LogResult("micFail", "Check if name is Displayed or Not", "Error on name");
			}

		boolean element4 = driver.element().isElementDisplayed(bidOrAskQty);
			if (element4 == true) {
				ReportManager.LogResult("micPass", "Check if bidOrAskQty is Displayed or Not",
						"bidOrAskQty is Displayed Successfully");
			} else {
				ReportManager.LogResult("micFail", "Check if bidOrAskQty is Displayed or Not", "Error on bidOrAskQty");
			}

			boolean element5 = driver.element().isElementDisplayed(lastPrice);
			if (element5 == true) {
				ReportManager.LogResult("micPass", "Check if last price is Displayed or Not",
						"last price is Displayed Successfully");
			} else {
				ReportManager.LogResult("micFail", "Check if last price is Displayed or Not", "Error on last price");
			}


			boolean element7 = driver.element().isElementDisplayed(performance);
			if (element7 == true) {
				ReportManager.LogResult("micPass", "Check if performance is Displayed or Not",
						"performance is Displayed Successfully");
			} else {
				ReportManager.LogResult("micFail", "Check if performance is Displayed or Not", "Error on performance");
			}

		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify Rename Portfolio",
					"Error onRename Portfolio: /n" + e.getMessage());
			e.printStackTrace();
		}
		ReportManager.navigatetoHome();
		BaseTest.executionStatus = "Success";
	}

}
