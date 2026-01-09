package Pages.UPM.Android;

import Helper.OtpReader;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import javax.mail.MessagingException;

import static Report.ReportManager.clickSkip;

public class InternationalBrokeragePage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;
    OtpReader otpReader;
    OtpPage otp;
    public InternationalBrokeragePage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    public static final By subscribeButton = By.id("com.alrajhicapital:id/create_new_portfolio") ;
    public static final By scrollV=By.xpath("(//android.widget.ScrollView)[1]");
    public static final By InvestmentFunds_Btn = By.id("com.alrajhicapital:id/if_pill");
    public static final By InternationalBroke_Btn = By.id("com.alrajhicapital:id/ib_pill");
    public static final By IBCreatePortfolio_Btn = By.id("com.alrajhicapital:id/subscribe_button_ib");
    public static final By StartTrade_Btn = By.id("com.alrajhicapital:id/subscribe_start_trade");
    public static final By Submit_Btn = By.id("com.alrajhicapital:id/submit");
    public static final By agreeAndSubmit_Btn = By.id("com.alrajhicapital:id/agree_submit");
    public static final By successMessage = By.id("com.alrajhicapital:id/feedback_sheet_title");
    public static final By doneBTN = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By plusBtn = By.id("com.alrajhicapital:id/web_plus_button");
    public static final By gotoARC = By.xpath("//android.widget.TextView[contains(@text,'Redirect to Alrajhi capital')]");
//    		driver.element().touch().swipeElementIntoView(scrollH, SaudiMarketLInk, TouchActions.SwipeDirection.LEFT);


    /// Actions ///
    @Step("subscribe in International Brokerage")
    public InternationalBrokeragePage SubscribeInInternationalBrokerage() throws InterruptedException, MessagingException {

            clickSkip();
            driver.element().click(InvestmentFunds_Btn);
            ReportManager.LogResult("micPass", "Click on Investment Funds Link", "Investment Funds Link Clicked Successfully");
            driver.element().click(InternationalBroke_Btn);
//            driver.element().touch().swipeElementIntoView(scrollV, subscribeButton, TouchActions.SwipeDirection.DOWN);
//            String text = "Create a new portfolio";
//            driver.getDriver().findElement(new AppiumBy.ByAndroidUIAutomator("new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().textContains(\"" + text + "\").instance(0))")).click();
            ReportManager.LogResult("micPass", "Click on International Brokerage Link", "International Brokerage Link Clicked Successfully");
//            Boolean Status;
//           try
//           {
//               Status = driver.getDriver().findElement(IBCreatePortfolio_Btn).isDisplayed();
//           }
//           catch (Exception e)
//           {
//               Status = false;
//           }
//            if (Status == true) {
            driver.element().verifyThat(IBCreatePortfolio_Btn).exists().perform();
            driver.element().click(IBCreatePortfolio_Btn);
            ReportManager.LogResult("micPass", "Click on create a new portfolio International Brokerage button", "create a new portfolio btn clicked successfully");
            driver.element().verifyThat(StartTrade_Btn).exists().perform();
            driver.element().click(StartTrade_Btn);
            ReportManager.LogResult("micPass", "Click on Start trade", "Start trade btn clicked successfully");
            driver.element().verifyThat(Submit_Btn).exists().perform();
            driver.element().click(Submit_Btn);
            ReportManager.LogResult("micPass", "Click on Submit", "Submit btn clicked successfully");
            driver.element().verifyThat(agreeAndSubmit_Btn).exists().perform();
            driver.element().click(agreeAndSubmit_Btn);
            ReportManager.LogResult("micPass", "Click on  Agree and Submit", "Agree and Submit btn clicked successfully");
        new OtpPage(driver).enterOtpFromMssgs();

//            boolean EStatus;
//            try {
//                EStatus = driver.element().isElementDisplayed(successMessage);
//            } catch (Exception e) {
//                EStatus = false;
//            }
//            if (EStatus) {
              driver.element().verifyThat(successMessage).text().isEqualTo("You have successfully opened an international trading account");
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                driver.element().click(doneBTN);
                driver.element().click(plusBtn);
                ReportManager.LogResult("micPass", "Click on Plus Button", "Plus Button Clicked Successfully");
                driver.element().click(gotoARC);
                ReportManager.LogResult("micPass", "Click on Redirect to Alrajhi capital Button", "Redirect to Alrajhi capital Button Clicked Successfully");
                Thread.sleep(3000);
//            } else {
//                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error showUp");
//            }
//            BaseTest.executionStatus = "Success";

        return this;
    }

}
