package Pages.ROBO.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.jsoup.Connection;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

public class Robo_ASAI_17850_Verify_InvestmentAmount {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public Robo_ASAI_17850_Verify_InvestmentAmount(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By subscribe = By.xpath("//android.widget.TextView[@text='Subscribe']");

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By goToMashorah = By.xpath("//android.widget.TextView[@text='Go to Mashorah']");

    public static final By agreeAndSubmit = By.xpath("//android.widget.TextView[@text='Agree and Submit']");

    public static final By confirm = By.xpath("//android.widget.TextView[@text='Confirm']");

    public static final By createYourPortfolio = By.xpath("//android.widget.Button[@content-desc='Create your portfolio']");

    public static final By investNow = By.xpath("//android.widget.Button[@text='Invest Now']");

    public static final By done = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By minAmountErrorMessage = By.xpath("//android.widget.TextView[contains(@text,'Amount should be Minimum')]");
    public static final By maxAmountErrorMessage = By.xpath("//android.widget.TextView[contains(@text,'Amount should be Maximum')]");


    public void verifyActivateFirstPortfolio() {


        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(subscribe);
            ReportManager.LogResult("micPass", "Click on subscribe tab ", "subscribe tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            Thread.sleep(5000);

            int endPoint = 1100;
            int width = 597;
            int startPoint = 1900;
            new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();

            driver.element().click(goToMashorah);
            ReportManager.LogResult("micPass", "Click on go to mashorah tab ", "go to mashorah tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(agreeAndSubmit);
            ReportManager.LogResult("micPass", "Click on agree abd submit tab ", "agree and submit tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Click on confirm tab ", "confirm tab Clicked Successfully");
            Thread.sleep(5000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(528, 494))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(528, 494))
                    .perform();
            Thread.sleep(5000);


            driver.element().click(createYourPortfolio);
            ReportManager.LogResult("micPass", "Click on create Your Portfolio tab ", "create Your Portfolio tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(investNow);
            ReportManager.LogResult("micPass", "Click on invest now tab ", "invest now tab Clicked Successfully");
            Thread.sleep(5000);

            driver.element().click(done);
            ReportManager.LogResult("micPass", "Click on done ", "done Clicked Successfully");
            Thread.sleep(5000);

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

    public Robo_ASAI_17850_Verify_InvestmentAmount verifyMinimumAndMaximumAmount() {
        try {
            Random rand = new Random();
            int minAmount = (int) (rand.nextInt((int) (100 - 1)));
            int maxAmount = (int) (rand.nextInt((int) (10000 + 1)));
            new Robo_ASA_17864_Confirm_Investment_Details(driver)
                    .selctSourceAndTo_USD(String.valueOf(minAmount));
            driver.touch().hideNativeKeyboard();
            //driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            System.out.println(minAmount);
            Boolean minStatus = driver.getDriver().findElement(minAmountErrorMessage).isDisplayed();
            if (minStatus == true) {
                ReportManager.LogResult("micPass", "Validate Minimum Amount", "Minimum Amount Not Allowed");
            }
            new Robo_ASA_17864_Confirm_Investment_Details(driver)
                    .selctSourceAndTo_USD(String.valueOf(maxAmount));
            System.out.println(maxAmount);
            Boolean maxStatus = driver.getDriver().findElement(maxAmountErrorMessage).isDisplayed();
            if (maxStatus == true) {
                ReportManager.LogResult("micPass", "Validate Maximum Amount", "Maximum Amount Not Allowed");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate Minimum and Maximum Amount", "Error to Validate Minimum and Maximum Amount");
            e.printStackTrace();
        }
        return this;
    }
}
