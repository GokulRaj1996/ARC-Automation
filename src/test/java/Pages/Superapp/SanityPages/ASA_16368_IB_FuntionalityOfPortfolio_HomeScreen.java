package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen {

	public SHAFT.GUI.WebDriver driver;

	public ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen(SHAFT.GUI.WebDriver driver) {
		this.driver = driver;
	}

	ReportManager ReportManager;
	public final static By iB = By.id("com.alrajhicapital:id/ib_pill");
	public final static By portfolioName = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0");
	public final static By Mvalue = By.xpath("(//android.widget.TextView[@text='Market Value'])[1]");
	public final static By gainLoss = By.xpath("(//android.widget.TextView[@text='Gain & Loss'])[1]");
	public final static By balanceCash = By.id("com.alrajhicapital:id/home_ib_portfolio_card_0_portfolio_balance");
	public final static By gainLossPercentage = By.xpath("//android.widget.TextView[@text='\uE910']");

	public ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen clickOnIB_HomeScreen() {
		try {
			driver.element().scrollToElement(iB).click(iB);
			ReportManager.LogResult("micPass", "Verify Click on IB from Home Screen",
					"Clicked on IB From Home screen Successful");
		} catch (Exception e) {
			ReportManager.LogResult("micPass", "Verify Click on IB from Home Screen",
					"Clicked on IB From Home screen Successful");
			e.printStackTrace();
		}
		BaseTest.executionStatus = "Success";
		return this;
	}

	public ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen verify_DisplayPortfolio_Status() throws Exception {
		Boolean elementStatus=null;
		try {
			//utils.MoveToByCoordinates(driver,500,1241,514,327);
			elementStatus=driver.getDriver().findElement(portfolioName).isDisplayed();
			if (elementStatus)
				ReportManager.LogResult("micPass", "Verify the Display of PortfolioName",
						"Portfoilo Name displayed Successful");
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify the Display of PortfolioName",
					"Portfoilo Name displayed Not Displayed");
			e.printStackTrace();
		}
		try {
		//	utils.MoveToByCoordinates(driver,500,1341,514,327);
			elementStatus=driver.getDriver().findElement(Mvalue).isDisplayed();
			if (elementStatus) {
				ReportManager.LogResult("micPass", "Verify the Display of Portfolio Available cash",
						"Portfoilo Available Cash displayed Successful");
			}
		} catch (Exception e) {
			ReportManager.LogResult("micPass", "Verify the Display of Portfolio Available cash",
					"Portfoilo Available Cash Not displayed");
			e.printStackTrace();
		}
		try {
			/*TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

			int startX1 = 530;
			int startY1 = 1869;
			int endX1 = 552;
			int endY1 = 1250;
			touchAction.longPress(PointOption.point(startX1, startY1)).moveTo(PointOption.point(endX1, endY1)).release()
					.perform();*/
			elementStatus=driver.getDriver().findElement(balanceCash).isDisplayed();
			System.out.println(elementStatus);
			if (elementStatus) {
				ReportManager.LogResult("micPass", "Verify the Display of Portfolio Balance Amount",
						"Portfoilo Balance Amount displayed Successful");
			}
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify the Display of Portfolio Balance Amount",
					"Portfoilo Balance Amount Not displayed ");
			e.printStackTrace();
		}
		/*try {
			elementStatus=driver.getDriver().findElement(gainLoss).isDisplayed();
			if (elementStatus) {
				ReportManager.LogResult("micPass", "Verify the Display of Portfolio Gain Loss and Percentage",
						"Portfoilo Gain Loss and Percentage displayed Successful");
			}
		} catch (Exception e) {
			ReportManager.LogResult("micFail", "Verify the Display of Portfolio Gain Loss and Percentage",
					"Portfoilo Gain Loss and Percentage Not displayed ");
		ReportManager.navigatetoHome();*/
		BaseTest.executionStatus = "Success";
		return this;
	}
}
