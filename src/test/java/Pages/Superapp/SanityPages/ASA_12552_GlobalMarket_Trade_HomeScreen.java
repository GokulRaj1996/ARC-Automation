

	package Pages.Superapp.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;

import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import org.openqa.selenium.By;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;


import java.time.Duration;
import java.util.Random;

	public class ASA_12552_GlobalMarket_Trade_HomeScreen {
		public SHAFT.GUI.WebDriver driver;
		ReportManager ReportManager;
		public ASA_12552_GlobalMarket_Trade_HomeScreen(SHAFT.GUI.WebDriver driver) {
			this.driver = driver;
		}



		public static final By stocks = By.xpath("(//android.widget.TextView[@content-desc=\"com.alrajhicapital:id/text_press\"])[47]");

		public static final By buy = By.xpath("//android.widget.TextView[@text=\"Buy\"]");
		public static final By tradeBtn = By.xpath("(//android.widget.TextView[@content-desc='com.alrajhicapital:id/t'])[2]");

		public static final By appleStocks = By.xpath("//android.widget.TextView[@text=\"AAPL\"]");


		public void verifyGlobalMarket() {

			try {
				ReportManager=new ReportManager(driver);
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
				new TouchAction((PerformsTouchActions) driver.getDriver()).tap(PointOption.point(540, 1563)).perform();

				ReportManager.LogResult("micPass", "Click on trade global Menu ", "Burger Menu Clicked Successfully");


				//Thread.sleep(5000);

				driver.element().click(stocks);
				ReportManager.LogResult("micPass", "Click on stocks Menu ", "Burger Menu Clicked Successfully");
				//Thread.sleep(5000);

				driver.element().click(appleStocks);
				ReportManager.LogResult("micPass", "Click on apple stoscks  ", "Burger Menu Clicked Successfully");
				//Thread.sleep(5000);

				driver.element().click(buy);
				ReportManager.LogResult("micPass", "Click on buy button", "Burger Menu Clicked Successfully");
                  BaseTest.executionStatus="Success";

			} catch (Exception e) {
				ReportManager.LogResult("micFail", "Verify  ", "Error onRename Portfolio: /n" + e.getMessage());
				e.printStackTrace();
			}


		}
    	  
    }

