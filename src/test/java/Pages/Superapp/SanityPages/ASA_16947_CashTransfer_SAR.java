package Pages.Superapp.SanityPages;

import Helper.utils;
import Pages.Superapp.IOS.DiscoverPage;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;

public class ASA_16947_CashTransfer_SAR {

    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_16947_CashTransfer_SAR(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By discover_icon = By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By gotitBTN = By.xpath("//android.widget.TextView[@text='Got it!']");

    public static final By myPortfolios = By.xpath("//android.widget.TextView[@text='My Portfolios']");

    public static final By allPortfolios = By.xpath("//android.widget.TextView[@text='All']");

    public static final By mahiPortfolio = By.xpath("//android.widget.TextView[@text='Mahi']");

    public static final By withdraw = By.xpath("//android.widget.TextView[@text='Withdraw']");

    public static final By arbAccount = By.xpath("//android.widget.TextView[@text='ARB Accounts']");

    public static final By arbAccountSar = By.xpath("//android.widget.TextView[@text='ARB Account - SAR']");

    //public static final By amountField=By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[7]/android.widget.EditText");

    public static final By transferCash = By.xpath("//android.widget.TextView[@text='Transfer Cash']");

    private final By amountFld = AppiumBy.xpath("//android.widget.EditText[@text='0.00']");

    public static By confirm = By.xpath("//android.widget.TextView[@text='Confirm']");


    public void verifyCashTransferSAR() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(discover_icon);
            ReportManager.LogResult("micPass", "Click on Discover tab ", "Discover tab Clicked Successfully");
            // Thread.sleep(5000);
            Report.ReportManager.clickGotit();
            Thread.sleep(2000);
            new DiscoverPage(driver)
                    .scrollAndClickOnMyIntPortfolios();

            driver.element().click(allPortfolios);
            ReportManager.LogResult("micPass", "Click on all Portfolios tab ", "all Portfolios tab Clicked Successfully");

            driver.element().touch().swipeElementIntoView("MAHI");
            //   Thread.sleep(5000);
            utils.waitForElementToPresent(driver, mahiPortfolio, 5);
            driver.element().click(mahiPortfolio);
            ReportManager.LogResult("micPass", "Click on mahi Portfolio tab ", "mahi Portfolio tab Clicked Successfully");
            //    Thread.sleep(5000);
            utils.waitForElementToPresent(driver, withdraw, 5);
            driver.element().click(withdraw);
            ReportManager.LogResult("micPass", "Click on withdraw tab ", "withdraw tab Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, arbAccount, 5);
            driver.element().click(arbAccount);
            ReportManager.LogResult("micPass", "Click on ARB Account tab ", "ARB Account tab Clicked Successfully");
            //   Thread.sleep(5000);
            utils.waitForElementToPresent(driver, arbAccount, 5);
            driver.element().click(arbAccountSar);
            ReportManager.LogResult("micPass", "Click on ARB Account SAR tab ", "ARB Account SAR tab Clicked Successfully");
            Thread.sleep(3000);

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
            utils.waitForElementToPresent(driver, confirm, 5);
            driver.element().click(confirm);
            ReportManager.LogResult("micPass", "Click on confirm tab ", "confirm tab Clicked Successfully");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
