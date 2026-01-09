package Pages.UPM.IOS;

import Helper.OtpReader;
import Helper.utils;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import javax.mail.MessagingException;

import java.time.Duration;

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
    public static final By subscribeButton = AppiumBy.accessibilityId("com.alrajhicapital:id/create_new_portfolio");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By InvestmentFunds_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_pill");
    public static final By InternationalBroke_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/ib_pill");
    public static final By IBCreatePortfolio_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe_button_ib");
    public static final By StartTrade_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/subscribe_start_trade");
    public static final By Submit_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    public static final By agreeAndSubmit_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/agree_submit");
    public static final By successMessage = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    public static final By exploreInternationalMarket_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By plusBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/web_plus_button");
    public static final By gotoARC = By.xpath("//android.widget.TextView[contains(@text,'Redirect to Alrajhi capital')]");
    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
//    		driver.element().touch().swipeElementIntoView(scrollH, SaudiMarketLInk, TouchActions.SwipeDirection.LEFT);


    /// Actions ///
    @Step("subscribe in International Brokerage")
    public InternationalBrokeragePage SubscribeInInternationalBrokerage() throws Exception {
        new HomePage(driver).clickOnInternationalTab().clickOnSubscribeInternaionalBtn(0);
        Report.ReportManager.LogResult("micPass", "Click on International Brokerage Link", "International Brokerage Link Clicked Successfully");
        driver.element().verifyThat(StartTrade_Btn).exists().perform();
        driver.element().click(StartTrade_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Start trade", "Start trade btn clicked successfully");
        driver.element().verifyThat(Submit_Btn).exists().perform();
        driver.element().click(Submit_Btn);
        Report.ReportManager.LogResult("micPass", "Click on Submit", "Submit btn clicked successfully");
        driver.element().verifyThat(agreeAndSubmit_Btn).exists().perform();
        Thread.sleep(Duration.ofSeconds(3));
        driver.element().click(agreeAndSubmit_Btn);
        Report.ReportManager.LogResult("micPass", "Click on  Agree and Submit", "Agree and Submit btn clicked successfully");
        new OtpPage(driver).enterOtpFromMssgs();
        driver.element().verifyThat(successMessage).text().isEqualTo("You have successfully opened an international trading account");
        Report.ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
        driver.element().click(exploreInternationalMarket_btn);
//        boolean EStatus;
//            try {
//                EStatus = driver.element().isElementDisplayed(successMessage);
//            } catch (Exception e) {
//                EStatus = false;
//            }
//            if (EStatus) {
//                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
//                driver.element().click(doneBTN);
//                driver.element().click(plusBtn);
//                ReportManager.LogResult("micPass", "Click on Plus Button", "Plus Button Clicked Successfully");
//                driver.element().click(gotoARC);
//                ReportManager.LogResult("micPass", "Click on Redirect to Alrajhi capital Button", "Redirect to Alrajhi capital Button Clicked Successfully");
//                BaseTest.executionStatus = "Success";
//                Thread.sleep(10000);
//            } else {
//                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error showUp");
//            }
        return this;
    }

}
