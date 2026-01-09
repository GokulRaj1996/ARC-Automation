package Pages.Superapp.Android;
import Pages.UPM.IOS.OtpPage;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumDriver;

import java.time.Duration;
import java.util.Queue;

import static io.appium.java_client.touch.offset.PointOption.point;


public class GiftsPage {

    Report.ReportManager ReportManager;
    SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public GiftsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///

    public final static By randm1 = By.id("com.alrajhicapital:id/_gift_title");
    public final static By amtError = By.id("com.alrajhicapital:id/from_amount_error");
    public final static By sendGift = By.id("com.alrajhicapital:id/send_gift_press");
    public final static By enterMobNum = By.id("com.alrajhicapital:id/recipient_mobile_number_input");
    public final static By proceedBtn = By.id("com.alrajhicapital:id/confirm_step_1_button_text");
    public final static By wrongAmount = By.id("com.alrajhicapital:id/from_amount");
    public final static By numErrorMessage = By.xpath("//android.widget.TextView[@text='Please enter a valid mobile number']");
    public final static By enterAmount = By.id("com.alrajhicapital:id/prices_0");
    public final static By enterDate = By.id("com.alrajhicapital:id/gift_fund_products_press_1_input");
    public final static By randm = By.xpath("//android.widget.TextView[@text='Swipe to select gift card design']");
    public final static By proceedBtn2 = By.id("com.alrajhicapital:id/confirm_step_3_button");
    public final static By fundTab = By.id("com.alrajhicapital:id/gift_fund_products_press_0_input");
    public final static By fund = By.id("com.alrajhicapital:id/_gift_product_item_btn_txt");
    public final static By confirmBtn = By.xpath("//android.widget.TextView[@text='Confirm']");
    public final static By otp = By.id("com.alrajhicapital:id/otp_input_0");
    public final static By giftMessage  = By.id("com.alrajhicapital:id/gifts_description_field");
    public final static By mutualFund = By.xpath("//android.widget.TextView[@text='Please select Fund']");
    public final static By alRajhiMonthlyDistributionFund = By.xpath("//android.widget.TextView[@text='Al Rajhi Monthly Distribution Fund 2']");
    public static final By otpContainer = AppiumBy.accessibilityId("com.alrajhicapital:id/otp_verification_otp_container");
    public final static By saveBtn = By.xpath("//android.widget.TextView[@text='Save']");



    /// Actions ///


    //AndroidDriver<WebElement> driver;

    @Step("Click on Send gift")
    public GiftsPage clickOnSendGift() {
        driver.element().click(sendGift);
        Report.ReportManager.LogResult("micPass", "click on send gift btn", "Send gift button Clicked Successfully");
        return this;
    }

    @Step("Click on Enter Mobile number")
    public GiftsPage clickOnEnterMobNumber(){
        driver.element().click(enterMobNum);//.typeAppend(enterMobNum,"537952053");
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("537952053").perform();
        ReportManager.LogResult("micPass","Enter Mobile Number","Mobile number Entered Successfully");
        driver.element().click(randm);
        return this;
    }

    @Step("Click on Enter Mobile number")
    public GiftsPage clickOnEnterValidnNum(){
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("537952053").perform();
        ReportManager.LogResult("micPass","Enter Mobile Number","Mobile number Entered Successfully");
        driver.element().click(randm);
        return this;
    }

    @Step("Click on Save buttonn")
    public GiftsPage clickOnSaveBtn() {
        driver.element().click(saveBtn);
        Report.ReportManager.LogResult("micPass", "click on save btn", "Save gift button Clicked Successfully");
        return this;
    }
    @Step("Click on Enter Mobile number")
    public GiftsPage enterWrongNumber() throws InterruptedException {
        driver.element().click(enterMobNum);//.typeAppend(enterMobNum,"537952053");
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("123456789").perform();
        ReportManager.LogResult("micPass","Enter Wrong Mobile Number","Wrong Mobile number Entered Successfully");
        driver.element().click(randm);

        driver.element().verifyThat(numErrorMessage).exists().perform();
        driver.getDriver().findElement(enterMobNum).clear();
       // driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.PREVIOUS);

        return this;
    }



    @Step("Click on Proceed Button")
    public GiftsPage clickOnProceedBtn() {
        driver.element().click(proceedBtn);
        Report.ReportManager.LogResult("micPass", "click on proceed btn btn", "proceed gift button Clicked Successfully");
        return this;
    }

    @Step("Click and select mutual funds")
    public GiftsPage clickOnMutualFund() {
        driver.element().click(mutualFund);
        Report.ReportManager.LogResult("micPass", "click on mutual funds", "mutual funds Clicked Successfully");
        driver.element().click(alRajhiMonthlyDistributionFund);
        Report.ReportManager.LogResult("micPass", "click on Al Rajhi Monthly Distribution Fund", "Al Rajhi Monthly Distribution Fund Clicked Successfully");
        return this;
    }

    @Step("Click and enter gift message")
    public GiftsPage clickOngiftMessage() {
        driver.element().click(giftMessage);
        Report.ReportManager.LogResult("micPass", "click on gift message", "gift message Clicked Successfully");
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("Happy Birthday").perform();
        Report.ReportManager.LogResult("micPass", "message entered", "message entered Successfully");
        driver.element().click(randm1);

        return this;
    }

    @Step("Enter the Otp")
    public GiftsPage EnterOTP() throws InterruptedException {
//            Thread.sleep(4000);
        driver.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        boolean eleStatus;
        try {
            System.out.println("Try to search on OTP input");
            eleStatus = driver.getDriver().findElement(otpContainer).isDisplayed();
        } catch (Exception e) {
            eleStatus = false;
        }
        if (eleStatus) {
            System.out.println("OTP input is found");
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys("1234").perform();
        } else {
            System.out.println("OTP input is NOT Found");
        }
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("1234").perform();
        Report.ReportManager.LogResult("micPass", "Enter the Otp", "OTP Entered Successfully");
        return this;
    }

    @Step("Click on Enter Amount")
    public GiftsPage clickOnEnterAmount() throws InterruptedException {
        driver.element().click(enterAmount);
        Report.ReportManager.LogResult("micPass", "click on enter amount", "Enter amount Clicked Successfully");
        Thread.sleep(5000);
        return this;
    }

    @Step("Click on Enter Amount")
    public GiftsPage enterLowAmount() throws InterruptedException {
        driver.element().click(enterAmount);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("1").perform();
        Report.ReportManager.LogResult("micPass", "Min. amount 10 SAR.Max amount 5 digits", "error message displayed Successfully");
        driver.element().verifyThat(amtError).exists().perform();
        Thread.sleep(5000);
        return this;
    }
    @Step("Click on Enter Amount")
    public GiftsPage enterHighAmount() throws InterruptedException {
        driver.element().click(enterAmount);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys("666666").perform();
        Report.ReportManager.LogResult("micPass", "Min. amount 10 SAR.Max amount 5 digits", "error message displayed Successfully");
        driver.element().verifyThat(amtError).exists().perform();
        Thread.sleep(5000);
        return this;
    }


    @Step("Click on Enter date")
    public GiftsPage clickOnEnterDate() {
       /* int endPoint = 1200;
        int width = 597;
        int startPoint = 1600;
        new TouchAction((PerformsTouchActions) driver.getDriver()).press(PointOption.point(width, startPoint)).waitAction().moveTo(PointOption.point(width, endPoint)).release().perform();
       // Thread.sleep(2000);*/
       // driver.touch().swipeElementIntoView(enterDate, TouchActions.SwipeDirection.UP);

       /* TouchAction action = new TouchAction(driver);
        action
                .press(point(startX, startY))
                .waitAction(waitOptions(Duration.ofMillis(800)))
                .moveTo(point(startX, endY))
                .release()
                .perform();*/

       /* JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)");*/

        driver.element().click(enterDate);
        //driver.touch().swipeElementIntoView(enterDate, TouchActions.SwipeDirection.DOWN);
        Report.ReportManager.LogResult("micPass", "click on enter date", "Enter date Clicked Successfully");
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(280, 1687)).perform();
        //Boolean elementstus=driver.element().isElementDisplayed(successMessage);
        return this;
    }


    @Step("Click on Save buttonn")
    public GiftsPage clickOnProceedBtn2() {
        driver.element().click(proceedBtn2);
        Report.ReportManager.LogResult("micPass", "click on save btn", "Save gift button Clicked Successfully");
        return this;
    }
    @Step("Click and Select funds")
    public GiftsPage clickOnFundsTab() {
        driver.element().click(fundTab);
        Report.ReportManager.LogResult("micPass", "click on funds tab", "Funds tab Clicked Successfully");
        driver.element().click(fund);
        Report.ReportManager.LogResult("micPass", "click on fund", "Fund Clicked Successfully");
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(231, 1867)).perform();
        return this;
    }

    @Step("Click on Confirm buttonn")
    public GiftsPage clickOnConfirmBtn() {
        driver.element().click(confirmBtn);
        Report.ReportManager.LogResult("micPass", "click on confirm btn", "confirm gift button Clicked Successfully");
        return this;
    }

    @Step("Enter OTP")
    public GiftsPage enterOtp() {
        driver.element().click(otp);
        driver.element().type(otp, "1234");
        Report.ReportManager.LogResult("micPass", "click on confirm btn", "confirm gift button Clicked Successfully");
        return this;
    }

    
}
