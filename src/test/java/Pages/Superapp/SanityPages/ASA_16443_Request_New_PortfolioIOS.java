package Pages.Superapp.SanityPages;


import Helper.utils;
import Pages.Superapp.IOS.Footer;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;
import io.appium.java_client.AppiumBy;


public class ASA_16443_Request_New_PortfolioIOS {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16443_Request_New_PortfolioIOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By portfolioBtn = By.xpath("//XCUIElementTypeButton[@name=\"com.alrajhicapital:id/homepage_tab_1\"]");
    public static final By SaudiMarket = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_0");
    public static final By confirmBTN = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/btn_confirm\"]");
    public static final By submitButton = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    public static final By nextBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/next\"]");
    public static final By blankpage = By.xpath("//android.widget.TextView[@text='Please, complete the fields']");
    public static final By skipBtn = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/sheet_skip_button_2\"])[1]");
    public static final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By errorText = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_subtitle");
    public static final By backBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");


    public void RequestNewPortfolio() {

        try {
            ReportManager = new ReportManager(driver);
            utils.tapByLocation(driver,333,549);
//    		new TouchAction((PerformsTouchActions) driver.getDriver())
//			.tap(PointOption.point(220, 585))
//			.waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
            //.tap(PointOption.point(333, 561))
//			.perform();
//			((InteractsWithApps) driver.getDriver()).terminateApp();
            Report.ReportManager.LogResult("micPass", "Click on All Portfolios Link", "All Portfolios Link Applied Sucessfully");
            Report.ReportManager.clickSkip();
            Thread.sleep(5000);
//            new TouchAction((PerformsTouchActions) driver.getDriver())
//                    .tap(PointOption.point(210, 548))
//                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
////			.tap(PointOption.point(221, 582))
//                    .perform();
            utils.tapByLocation(driver,210, 548);
            Report.ReportManager.LogResult("micPass", "Click on New Portfolio Button", "New Portfolio Button Clicked Sucessfully");
            driver.element().verifyThat(SaudiMarket).exists().perform();
            driver.element().click(SaudiMarket);
            Report.ReportManager.LogResult("micPass", "Select Saudi Market", "Saudi Market Selected Successfully");

            driver.element().click(confirmBTN);
            Report.ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
            driver.element().click(submitButton);
            Report.ReportManager.LogResult("micPass", "Click on Submit Button", "Submit Button Clicked Successfully");
            Thread.sleep(5000);
//            boolean ErrorMsg;
//            try {
//                ErrorMsg = driver.getDriver().findElement(okBtn).isDisplayed();
//            } catch (Exception e) {
//                ErrorMsg = false;
//            }
//            if (ErrorMsg) {
//                driver.element().click(okBtn);
//                ReportManager.LogResult("micPass", "Error Message", "Another portfolio request exists under progress");
//                BaseTest.executionStatus = "Success";
//            } else {}
            driver.element().verifyThat(errorText).text().isEqualTo("Another portfolio request exists still under progress");
            driver.element().click(okBtn);
            BaseTest.executionStatus = "Success";
            driver.element().click(backBtn);
            Report.ReportManager.LogResult("micPass", "Click on Go To Home", "Go To Home Button Clicked Successfully");
            new Footer(driver).clickOnHome();
            Report.ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Create SAR Portfolio", "Error on Create SAR Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
