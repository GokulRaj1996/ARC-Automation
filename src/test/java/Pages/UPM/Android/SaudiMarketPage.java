package Pages.UPM.Android;

import Helper.utils;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.SaudiPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SaudiMarketPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public SaudiMarketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
//    public static final By scrollH = By.xpath("(//android.widget.HorizontalScrollView)[2]");
    public static final By SaudiMarket_Btn = By.id("com.alrajhicapital:id/sm_pill");
    public static final By pendingTXT = By.id("Pending");
    public static final By subscribe_BTN = By.id("com.alrajhicapital:id/subscribe_button_lb");
    public static final By startTrading_BTN = By.id("com.alrajhicapital:id/subscribe_start_trade");
    public static final By submit_BTN = By.id("com.alrajhicapital:id/submit");
    public static final By success_TXT = By.id("Success!");


    public static final By NPortfolioConfirm_Btn = By.id("com.alrajhicapital:id/btn_confirm");
    public static final By NPortfolioSubmit_Btn = By.id("com.alrajhicapital:id/submit");
    public static final By scrollH = By.xpath("(//android.widget.HorizontalScrollView)[3]");
    //    public static final By scrollH = By.xpath("(//android.view.ViewGroup[@content-desc=\"view_item\"])[24]/android.widget.HorizontalScrollView[2]");
    public static final By createNPortfolio_BTN = By.id("com.alrajhicapital:id/add_portfolios_button");
    public static final By saudiMarket_Option = By.id("com.alrajhicapital:id/select_market_modal_option_0");
    public static final By successTXT = By.id("com.alrajhicapital:id/title_text");
    public static final By goToHome_BTN = By.id("Go to Home");
    private final By saudiMarketOption = AppiumBy.id("com.alrajhicapital:id/select_market_modal_option_0");
    private final By confirmBtn = By.id("com.alrajhicapital:id/btn_confirm");
    private final By submitBtn = By.id("com.alrajhicapital:id/submit");
    private final By feedbackSheet_goToSaudiMarket = By.id("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By feedbackSheet_subtitle = By.id("com.alrajhicapital:id/subtitle_text");
    private final By myPortfoliosSaudi = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_my_portfolios");


    /// Actions ///
    @Step("Check if the user auto subscribe in saudi market")
    public SaudiMarketPage CheckAutoSubscribeInSaudiMarket() throws InterruptedException {
            Report.ReportManager.clickSkip();
            Thread.sleep(3000);
            driver.element().click(SaudiMarket_Btn);
            Report.ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Successfully");
            utils.MoveToByCoordinates(driver, 523, 1707, 555, 1229);
            boolean pendingTxtStatus;
            boolean subscribeBtnStatus;

            try {
                Thread.sleep(5000);
                subscribeBtnStatus = driver.getDriver().findElement(subscribe_BTN).isDisplayed();
            } catch (Exception e) {
                subscribeBtnStatus = false;
            }
            try {
                Thread.sleep(3000);
                pendingTxtStatus = driver.getDriver().findElement(pendingTXT).isDisplayed();
            } catch (Exception e) {
                pendingTxtStatus = false;
            }


            if (subscribeBtnStatus) {
                Report.ReportManager.LogResult("micPass", "Validate the LB subscription status", "The status is subscribe");
               driver.element().verifyThat(subscribe_BTN).exists().perform();
                driver.element().click(subscribe_BTN);
                driver.element().verifyThat(startTrading_BTN).exists().perform();
                driver.element().click(startTrading_BTN).click(submit_BTN);
                driver.element().verifyThat(successTXT).exists().perform();
                driver.element().getText(success_TXT).equalsIgnoreCase("Success!");
                driver.element().click(submit_BTN);
                ReportManager.LogResult("micPass", "LB subscription", "The subscription is done");
            } else if (pendingTxtStatus) {
                driver.element().getText(pendingTXT).equalsIgnoreCase("Pending");
                ReportManager.LogResult("micPass", "Validate the LB subscription status", "The status is pending");
            }
        return this;
    }

    @Step("Create new portfolio")
    public SaudiMarketPage CreateAdditionalPortfolioInSaudiMarket(String IdType) throws Exception {
            if (IdType.equalsIgnoreCase("NotFresh")) {
                // this part for the users that already onboarded
//                Thread.sleep(3000);
//                driver.element().click(SaudiMarket_Btn);
//                ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Successfully");
//                utils.MoveToByCoordinates(driver, 523, 1707, 555, 1229);
//                Thread.sleep(2000);
//                Report.ReportManager.closeSurvey();
                new Footer(driver).clickOnDiscover();
                new DiscoverPage(driver).clickOnMySaudiPortfolios();
                new SaudiPortfolioPage(driver).clickOnNewPortfolioUPM();
                new SaudiMarketPage(driver).selectSaudiMarketOption();
                new SaudiMarketPage(driver).verifyOnFeedBackSheetMsg(" The new portfolio has been created successfully.");
            } else {
//                driver.element().touch().swipeElementIntoView(scrollH, createNPortfolio_BTN, TouchActions.SwipeDirection.RIGHT);
                utils.MoveToByCoordinates(driver,983,1548,669,1548);
                Report.ReportManager.LogResult("micPass", "swipe to create new portfolio btn", "Swiped Successfully");
                driver.element().verifyThat(createNPortfolio_BTN).exists().perform();
                driver.element().click(createNPortfolio_BTN);
                Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "Clicked Successfully");
                driver.element().verifyThat(saudiMarketOption).exists().perform();
                driver.element().click(saudiMarket_Option);
                Report.ReportManager.LogResult("micPass", "tap on saudi market option", "Clicked Successfully");
                driver.element().click(NPortfolioConfirm_Btn);
                Report.ReportManager.LogResult("micPass", "tap on Confirm Btn", "Confirm Btn Clicked Successfully");
                driver.element().click(NPortfolioSubmit_Btn);
                Report.ReportManager.LogResult("micPass", "tap on Submit Btn", "Submit Btn Clicked Successfully");

                String text = driver.element().getText(successTXT);
                System.out.println("The text is " + text);
                driver.element().getText(successTXT).equalsIgnoreCase("Success!");
                driver.element().click(goToHome_BTN);
            }
        return this;
    }

    @Step("select saudi market option")
    public SaudiMarketPage selectSaudiMarketOption() {
        driver.element().verifyThat(saudiMarketOption).exists().perform();
        driver.touch().tap(saudiMarketOption);
        driver.element().verifyThat(confirmBtn).exists().perform();
        driver.touch().tap(confirmBtn);
        driver.element().verifyThat(submitBtn).exists().perform();
        driver.touch().tap(submitBtn);
        Report.ReportManager.LogResult("micPass", "select saudi market option", "selected Successfully");
        return this;
    }

    @Step("verify on success message")
    public SaudiMarketPage verifyOnFeedBackSheetMsg(String Message) {
        driver.element().verifyThat(feedbackSheet_subtitle).text().isEqualTo(Message);
        driver.element().verifyThat(feedbackSheet_goToSaudiMarket).exists().perform();
        driver.touch().tap(feedbackSheet_goToSaudiMarket);
        Report.ReportManager.LogResult("micPass", "verify on success message", "verified Successfully");
        return this;
    }
}
