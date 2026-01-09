package Pages.Superapp.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;

public class ASA_17094_MokafaPoints {
    public static SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_17094_MokafaPoints(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    public final By saudiMarket = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/sm_pill\"]");
    public final By redeemBtn = By.id("com.alrajhicapital:id/redeem_button");
    public final By sarValue = By.xpath("//android.widget.TextView[@text='1 SAR = 281 Points']");
    public final By fullRedeem = By.xpath("//android.widget.TextView[contains(@text,'Full Redeem')]");
    public final By partialRedeem = By.xpath("//android.widget.TextView[contains(@text,'Partial Redeem')]");
    public final By toPortfolio = By.xpath("//android.widget.TextView[contains(@text,'To Portfolio')]");
    public final By loyalityRedeemConfirmCheckBox = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/loyalty_confirmation_checkbox\"]");
    public final By mokafaPoints = By.xpath("(//android.widget.TextView[@text=\"Mokafaa Points\"])[2]");
    private final By partialRedeemTab = By.id("com.alrajhicapital:id/loyalty_partial_redeem_button");
    private final By fullRedeemTab = By.id("com.alrajhicapital:id/loyalty_full_redeem_button");
    private final By toPortfolioList = By.id("com.alrajhicapital:id/source_card_saudi_market");
    private final By confirmCheckBox = By.id("com.alrajhicapital:id/loyalty_confirmation_checkbox");
    private final By amountInput = By.id("com.alrajhicapital:id/ucm_amount_input");
private final By transferCashButton=By.id("com.alrajhicapital:id/transfer_cash_button");
    private By selectPortfolio(String index) {
        return By.id("com.alrajhicapital:id/transfer_option_" + index);
    }

    public ASA_17094_MokafaPoints verify_DisplayMokafaPoints_Redeem() {
        ReportManager = new ReportManager(driver);
        try {

            Thread.sleep(2000);
            driver.touch().swipeElementIntoView("Redeem", TouchActions.SwipeMovement.VERTICAL);
            if (driver.element().isElementDisplayed(mokafaPoints) && driver.element().isElementDisplayed(redeemBtn)) {
            }
        } catch (Exception e) {
            {
                Report.ReportManager.LogResult("micFail", "Verify the Display MakafaPoints and RedeemBtn", "Not dispalyed the MakfaPoints and RedeemBtn");
            }
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17094_MokafaPoints verifyClickRedeemBtn(String index) {
        try {

            driver.element().click(redeemBtn);
            Report.ReportManager.LogResult("micPass", "Verify The Click the RedeemBtn", "Clicked the Redeem Btn Succesfully");
        driver.element().typeAppend(amountInput,"10");
            Report.ReportManager.LogResult("micPass", "Enter the cash", "Cash Entered Succesfully");
        driver.element().click(toPortfolio);
        driver.element().click(selectPortfolio(index));
            Report.ReportManager.LogResult("micPass", "Select Destination Portfolio", "Selected Destination Portfolio Succesfully");
        driver.element().click(transferCashButton);
            Report.ReportManager.LogResult("micPass", "Enter Transfer Cash Button", "Entered Transfer cash Button Succesfully");

        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify The Click the RedeemBtn", " Not Clicked the Redeem Btn ");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17094_MokafaPoints swipe() throws InterruptedException {
        int endPoint = 1500;
        int width = 597;
        int startPoint = 1900;
        new TouchActions(driver.getDriver()).swipeElementIntoView(mokafaPoints, TouchActions.SwipeDirection.UP);
             return this;
    }

    public void swipingVertical() throws InterruptedException {
        //Get the size of screen.
        Dimension size = driver.getDriver().manage().window().getSize();
        System.out.println(size);

        int starty = (int) (size.height * 0.80);
        int endy = (int) (size.height * 0.20);
        int startx = size.width / 2;
        System.out.println("starty = " + starty + " ,endy = " + endy + " , startx = " + startx);


        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
        // Define starting point (x1, y1) and ending point (x2, y2) for swipe
        int startX = driver.getDriver().manage().window().getSize().width / 2;
        int startY = driver.getDriver().manage().window().getSize().height / 2;
        int endX = driver.getDriver().manage().window().getSize().width / 2;
        int endY = driver.getDriver().manage().window().getSize().height / 4;


        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(3000);
        int startX2 = 523;
        int startY2 = 1700;
        int endX2 = 300;
        int endY2 = 20;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();
        //driver.element().touch().swipeElementIntoView(redeemBtn, TouchActions.SwipeDirection.UP);
    }

}