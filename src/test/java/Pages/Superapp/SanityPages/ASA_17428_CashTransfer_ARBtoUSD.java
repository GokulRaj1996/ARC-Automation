package Pages.Superapp.SanityPages;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Random;

public class ASA_17428_CashTransfer_ARBtoUSD {


    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17428_CashTransfer_ARBtoUSD(SHAFT.GUI.WebDriver driver)
    {
        this.driver = driver;
    }


    public static final By saudiSectors = By.xpath("//android.widget.TextView[@text='Saudi Sectors']");
    private final By amountInputIOS = By.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/ucm_amount_input\"]");

    public static final By energyStock = By.xpath("//android.widget.TextView[@text='Energy']");
    private final By doneKeyBoardBtn = AppiumBy.accessibilityId("Done");
    public static final By materialsStocks = By.xpath("//android.widget.TextView[@text='Materials']");

    public static final By viewMoreBtn = By.xpath("//android.widget.TextView[@text='View More']");

    public static final By discover_icon=By.id("com.alrajhicapital:id/homepage_tab_4");//new element

    public static final By selectOptionARBAcc=By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/a\"])[3]\n");
    public static final By ARBAccounts=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/source_card_arb_account\"]");

    public static final By reinvesttoggleButton=By.id("(//android.view.ViewGroup[@content-desc=\"view_item\"])[1]/android.widget.ScrollView/android.view.ViewGroup");






    public void verifyExploreSectorFunctionality() {


        try {
            ReportManager = new ReportManager(driver);
            Random rand = new Random();
            int RN = rand.nextInt(99);
            Thread.sleep(3000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(64,680))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                    .tap(PointOption.point(64,680))
                    .perform();

            Thread.sleep(3000);


            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(83,801))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                    .tap(PointOption.point(83,801))
                    .perform();
            Thread.sleep(3000);


            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(95,403))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                    .tap(PointOption.point(95,403))
                    .perform();
            Thread.sleep(3000);

            ReportManager.LogResult("micpass", "add cash", "add cash is clicked");

            //   driver.element().click(ARBAccounts);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(174,543))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                    .tap(PointOption.point(174,543))
                    .perform();
            Thread.sleep(3000);
            Thread.sleep(3000);


            ReportManager.LogResult("micpass", "ARBAccount", " ARB Account  is clicked");

            Thread.sleep(3000);
            try {
                driver.element().click(selectOptionARBAcc);
            }
            catch(NoSuchElementException e){

                new TouchAction((PerformsTouchActions) driver.getDriver())
                        .tap(PointOption.point(250,740))
                        .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                        .tap(PointOption.point(250,740))
                        .perform();
                Thread.sleep(3000);
            }
            Thread.sleep(3000);


            ReportManager.LogResult("micpass", "selectOptionARBAcc", " selectOptionARBAcc  is clicked");




            ReportManager = new ReportManager(driver);
            driver.element().typeAppend(amountInputIOS,"1")
                    .touch().tap(doneKeyBoardBtn);
            Report.ReportManager.LogResult("micPass","enter transfer amount","amount entered successfully");

            Thread.sleep(3000);


            /*



            driver.touch().swipeElementIntoView(scrollView, reinvesttoggleButton, TouchActions.SwipeDirection.DOWN);

            boolean element2 = driver.element().isElementDisplayed(energyStock);
            if (element2 == true) {
                ReportManager.LogResult("micPass", "Check if energy stocks is Displayed or Not", " energy stocks is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if  energy stocks is Displayed or Not", "Error on energy stocks ");
            }


            boolean element3 = driver.element().isElementDisplayed(materialsStocks);
            if (element3 == true) {
                ReportManager.LogResult("micPass", "Check if materials Stocks is Displayed or Not", "saudi Sectors is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if materials Stocks is Displayed or Not", "Error on materials Stocks");
            }



            driver.element().click(viewMoreBtn);
            ReportManager.LogResult("micPass", "Click on View more button ", "View more button Clicked Successfully");
            Thread.sleep(5000);
*/
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Rename Portfolio", "Error onRename Portfolio: /n" + e.getMessage());
            e.printStackTrace();
        }

        BaseTest.executionStatus="Success";



    }





}
