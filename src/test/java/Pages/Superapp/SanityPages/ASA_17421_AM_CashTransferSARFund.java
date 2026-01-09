package Pages.Superapp.SanityPages;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;

import Helper.OtpReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ASA_17421_AM_CashTransferSARFund {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17421_AM_CashTransferSARFund(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");

    public static final By myPortfolios = By.id("com.alrajhicapital:id/if_my_portfolios");

    //public static final By allPortfolios = By.id("com.alrajhicapital:id/all_pill");

    public static final By mahiPortfolio = By.id("com.alrajhicapital:id/home_if_portfolio_card_1");

    public static final By withdraw = By.xpath("//android.widget.TextView[@text='Withdraw']");

    public static final By arbAccount = By.xpath("//android.widget.TextView[@text='ARB Accounts']");

    public static final By arbAccountSar = By.xpath("//android.widget.TextView[@text='ARB Account - SAR']");

    //public static final By amountField=By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[7]/android.widget.EditText");

    public static final By transferCash = By.xpath("//android.widget.TextView[@text='Transfer Cash']");

    private final By amountFld = AppiumBy.xpath("//android.widget.EditText[@text='0.00']");

    public static By confirm = By.xpath("//android.widget.TextView[@text='Confirm']");


    public static By Validation = By.xpath("//android.widget.TextView[@text=\"Your cash transfer has been sent successfully\"]");


    public void verifyAMCashTransferSARFund() {


        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            Report.ReportManager.clickGotit();
            driver.touch().swipeElementIntoView("Investment Funds");
            //  Thread.sleep(3000);
            utils.waitForElementToPresent(driver, myPortfolios, 5);
            driver.element().click(myPortfolios);

            driver.touch().swipeElementIntoView("June24");

            driver.element().click(mahiPortfolio);
            ReportManager.LogResult("micPass", "Click on mahi Portfolio tab ", "mahi Portfolio tab Clicked Successfully");
            //   Thread.sleep(5000);
            utils.waitForElementToPresent(driver, withdraw, 5);
            driver.element().click(withdraw);
            ReportManager.LogResult("micPass", "Click on withdraw tab ", "withdraw tab Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, arbAccount, 5);
            driver.element().click(arbAccount);
            ReportManager.LogResult("micPass", "Click on ARB Account tab ", "ARB Account tab Clicked Successfully");
            //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver, arbAccountSar, 5);
            driver.element().click(arbAccountSar);
            ReportManager.LogResult("micPass", "Click on ARB Account SAR tab ", "ARB Account SAR tab Clicked Successfully");
            Thread.sleep(2000);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(528, 494))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .tap(PointOption.point(528, 494))
                    .perform();
            utils.waitForElementToPresent(driver, amountFld, 5);
            driver.element().typeAppend(amountFld, "1.0")
                    .performTouchAction().hideNativeKeyboard();


            driver.element().click(transferCash);
            ReportManager.LogResult("micPass", "Click on transfer cash tab ", "Transfer cash tab Clicked Successfully");
          //  Thread.sleep(5000);
            utils.waitForElementToPresent(driver,confirm,5);
            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Click on confirm tab ", "confirm tab Clicked Successfully");
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys(OtpReader.otpReader(driver,"NotUCM")).perform();

            try {
                driver.element().isElementDisplayed(Validation);
                ReportManager.LogResult("micPass", "Your cash transfer has been sent successfully", "is Displayed");
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "Your cash transfer has been sent successfully", "is NOT Displayed");

            }



        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

    }


}




