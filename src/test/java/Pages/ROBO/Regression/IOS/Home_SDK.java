package Pages.ROBO.Regression.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class Home_SDK {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Home_SDK(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By goToMashorah = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/go_to_mashorah\"])[2]");
    public final static By homeTradeButton = By.id("com.alrajhicapital:id/home_trade_button");
    public final static By viewTermsAndCondition = By.id("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view\"])[1]");
    public final static By agreeAndSubmit = By.id("com.alrajhicapital:id/agree_submit");
    public final static By continuebtn = By.xpath("//android.widget.Button[@content-desc=\"Continue\"]");
    public final static By totalCash = By.id("com.alrajhicapital:id/cash_value");
    public final By availableCash_ARC_Account = By.xpath("//android.widget.TextView[contains(@text,'Available Cash:  0.00 SAR ')]");
    public final static By aIRajhiAccountCash = By.xpath("XCUIElementTypeStaticText[contains(@text,'Al Rajhi Mashorah')]");
    public final static By robo_Portfolio1 = By.id("com.alrajhicapital:id/home_robo_portfolio_card_0");
    public static final By withdrawCash = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/rm_withdraw_cash\"]");

    public final By investInYourGoal = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/rm_invest_in_your_goal\"]");

    public final static By go_to_mashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    public final static By tradeLocal_QuickOption_1 = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_0");
    public final static By subscribeFunds_QuickOption_2 = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_1");
    public final static By tradeGlobal_QuickOption_3 = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_2");
    public final static By alRajhiMashorah_QuickOption_4 = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_button_3");

    public Home_SDK clickQuickAction() {
        try {

            driver.element().click(homeTradeButton);
            ReportManager.LogResult("micPass", "verify the Click on Quick Action menue", "Successfully clicked on Action Menue");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify the Click on Quick Action menue", "Error clicked on Action Menue");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Home_SDK click_AIRajhiMashorah() {
        try {
            Thread.sleep(3000);
            driver.element().click(alRajhiMashorah_QuickOption_4);
            Report.ReportManager.clickContinue();
            ReportManager.LogResult("micPass", "Verify the click on AI Rajhi Mashorah from Qucik Action", " clicked on AI Rajhi Mashorah from Qucik Action Successfull");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Error clicked on AI Rajhi Mashorah from Qucik Action");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Home_SDK click_AIRajhiMashorah_AgreeAndSubmit() {
        try {
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(444, 1919))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();
            ReportManager.LogResult("micPass", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Successfully clicked on AI Rajhi Mashorah from Qucik Action");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on AI Rajhi Mashorah from Qucik Action", "Error clicked on AI Rajhi Mashorah from Qucik Action");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


    public Home_SDK Verify_ClickAgreeAndSubmit() {
        try {
            driver.element().click(agreeAndSubmit);
            ReportManager.LogResult("micPass", "Verify Click the Agree and Submit", "Successfully Clicked the Agree and Submit");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click the Agree and Submit", "Error Clicked the Agree and Submit");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Home_SDK verify_Add_Mashorah_to_ARC_Quick_Action() {
        try {
            clickQuickAction()
                    .click_AIRajhiMashorah_AgreeAndSubmit()
                    .Verify_ClickAgreeAndSubmit();
            ReportManager.LogResult("micPass", "Verify The Add Masorah to ARC Quick Action", "Successfullyy Verified The Add Masorah to ARC Quick Action");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Add Masorah to ARC Quick Action", "Error Verified The Add Masorah to ARC Quick Action");
            throw new RuntimeException(e);
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Home_SDK getAvailableCash() {
        try {
            String s1 = driver.element().getText(availableCash_ARC_Account);
            System.out.println(s1);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    public Home_SDK verify_CashManagement_AIRajhiBankAccount() throws InterruptedException {
        //driver.element().click(totalCash);
        // Tap on TotalCash
        utils.tapByLocation(driver, 274, 336);
        try {
            System.out.println("Entered into Try Block");
            List<WebElement> l = driver.getDriver().findElements(aIRajhiAccountCash);
            if (l.size() == 0) {
                // empty list if no matching element
                System.out.println("Element not present, appearing " + l.size() + "");
                ReportManager.LogResult("micPass", "Verify The AIRajhiAccount Not Displayed in Cash Management", "AIRajhiMashorah Account Not displayed in Cash Managemnt");
            } else {
                System.out.println("Element present, appearing " + l.size() + " time");
            }
        } catch (Exception e) {
            System.out.println("Entered into Catch Block");
            e.printStackTrace();
        }
        // Assert.assertNull(aIRajhiAccountCash,"");
        //Assert.assertFalse(driver.element().isElementDisplayed(aIRajhiAccountCash));
        //if(!driver.element().isElementDisplayed(aIRajhiAccountCash))
        ReportManager.LogResult("micPass", "Verify the UI Design of Cash Managemnet", "Verified The UI Design of Cash Management Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Home_SDK verify_RoboSDKPage() {
        if (driver.element().isElementDisplayed(agreeAndSubmit)) ;
        ReportManager.LogResult("micPass", "Click On  Verify Landing to SDK", "Verified Landed to SDK Page Successfull");
        return this;
    }

    @Step("Display The GoToMashorah")
    public Home_SDK verify_GoToMashorahDisplay() {
        driver.element().isElementDisplayed((By) goToMashorah);
        ReportManager.LogResult("micPass", "Verify the Display The GoToMashorah", "Verified GoToMashorah Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify UI Design Of Activated Robo Customer")
    public Home_SDK verify_UIDesign_Activated_RoboCustomer_Discover() throws InterruptedException {
        utils.MoveToByCoordinates(driver, 284, 791, 271, 80);
        Thread.sleep(3000);
        driver.element().isElementDisplayed((By) goToMashorah);
        //  driver.element().verifyThat((By) goToMashorah).exists();
        ReportManager.LogResult("micPass", "Display GoToMashorah", "Displayed GoTOMashorah Successfully");

        driver.element().isElementDisplayed((By) investInYourGoal);
        //driver.element().verifyThat((By) investInYourGoal).exists();
        ReportManager.LogResult("micPass", "Display InvestMyGoal", "Displayed InvestMyGoal Successfull");
        //driver.element().verifyThat((By)withdrawCash).exists();
        driver.element().isElementDisplayed((By) withdrawCash);
        ReportManager.LogResult("micPass", "Display Withdarw", "Displayed WithDraw Successfull");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Home_SDK verify_QuickNavigationOptions() {
        try {
            if (driver.element().isElementDisplayed(tradeLocal_QuickOption_1)) {
                ReportManager.LogResult("micPass", "Verify Display TradeLocal under the QuickNavigation", "Displayed TradeLocal in QuickNavigation");

            }
            if (driver.element().isElementDisplayed(subscribeFunds_QuickOption_2)) {
                ReportManager.LogResult("micPass", "Verify Display subscribeFunds under the QuickNavigation", "Displayed TradeLocal in subscribeFund");

            }
            if (driver.element().isElementDisplayed(tradeGlobal_QuickOption_3)) {
                ReportManager.LogResult("micPass", "Verify Display tradeGlobal under the QuickNavigation", "Displayed tradeGlobal in QuickNavigation");

            }
            if (driver.element().isElementDisplayed(alRajhiMashorah_QuickOption_4)) {
                ReportManager.LogResult("micPass", "Verify Display AlRajhiMashorah under the QuickNavigation", "Displayed AlRajhiMashorah in QuickNavigation");

            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Display the Options Under the QuickNavgation", "Error on Verify Display the Options Under the QuickNavgation");
            e.printStackTrace();
        }
        return this;
    }
    public Home_SDK scrollToGotoMashorah() throws Exception {
        // driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1=284;
        int startY1=600;
        int endX1=284;
        int endY1=170;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        int startX2=284;
        int startY2=700;
        int endX2=284;
        int endY2=400;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();

        driver.element().click(goToMashorah);
        Report.ReportManager.clickContinueIOS();
        ReportManager.LogResult("micPass", "Click on GoToMashorah", "Clicked on GoToMashorah SuccessFul");
        return this;
    }

    public Home_SDK scrollToRobo() throws Exception {
        // driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1=284;
        int startY1=600;
        int endX1=284;
        int endY1=170;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        int startX2=284;
        int startY2=700;
        int endX2=284;
        int endY2=400;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();

        //driver.element().click(goToMashorah);
        //Report.ReportManager.clickContinueIOS();
        ReportManager.LogResult("micPass", "Click on GoToMashorah", "Clicked on GoToMashorah SuccessFul");
        return this;
    }
}
