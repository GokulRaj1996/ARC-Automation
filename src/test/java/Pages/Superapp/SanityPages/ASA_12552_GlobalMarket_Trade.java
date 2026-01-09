

	package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import org.openqa.selenium.By;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;


import java.time.Duration;
import java.util.Random;

	public class ASA_12552_GlobalMarket_Trade {
		public SHAFT.GUI.WebDriver driver;

		public ASA_12552_GlobalMarket_Trade(SHAFT.GUI.WebDriver driver) {
			this.driver = driver;
		}



		public static final By stocks = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[47]");

		public static final By buy = By.xpath("//android.widget.TextView[@text=\"Buy\"]");
		public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");

		public static final By appleStocks = By.xpath("//android.widget.TextView[@text=\"AAPL\"]");

		public static final By tradeGlobal = By.id("(//android.view.ViewGroup[@content-desc='view_item'])[26]");





		public void verifyGlobalMarket() {

			try {

				Random rand = new Random();
				int RN = rand.nextInt(99);
				driver.element().click(tradeBtn);
				ReportManager.LogResult("micPass", "Click on Trade Button", "Trade Button Clicked Sucessfully");
				//Thread.sleep(5000);

				try {
					new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(540, 1563)).perform();
				} catch (Exception e) {
					new TouchAction((PerformsTouchActions) driver.getDriver())
							.tap(PointOption.point(540, 1563))
							.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
							.tap(PointOption.point(540, 1563))
							.perform();
				}
				driver.element().click(tradeGlobal);
				ReportManager.LogResult("micPass", "Click on Burger Menu ", "Burger Menu Clicked Successfully");
				//Thread.sleep(5000);
				utils.waitForElementToPresent(driver,stocks,4);
				driver.element().click(stocks);
				ReportManager.LogResult("micPass", "Click on Burger Menu ", "Burger Menu Clicked Successfully");
			//	Thread.sleep(5000);
				utils.waitForElementToPresent(driver,appleStocks,4);
				driver.element().click(appleStocks);
				ReportManager.LogResult("micPass", "Click on Burger Menu ", "Burger Menu Clicked Successfully");
				//Thread.sleep(5000);
				utils.waitForElementToPresent(driver,buy,4);
				driver.element().click(buy);
				ReportManager.LogResult("micPass", "Click on Burger Menu ", "Burger Menu Clicked Successfully");
						} catch (Exception e) {
				ReportManager.LogResult("micFail", "Verify  ", "Error onRename Portfolio: /n" + e.getMessage());
				e.printStackTrace();
			}


		}
    	  
    }

