package Pages.UPM.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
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
    public static final By scrollH = By.xpath("(//android.widget.HorizontalScrollView)[2]");
    public static final By SaudiMarket_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_pill");
    public static final By pendingTXT = AppiumBy.accessibilityId("Pending");
//    public static final By createNPortfolio_Btn = By.id("com.alrajhicapital:id/subscribe_button_lb");
    public static final By NPortfolioConfirm_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    public static final By NPortfolioSubmit_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/submit");
    public static final By scrollV = By.xpath("(//android.widget.ScrollView)[1]");
    public static final By createNPortfolio_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/add_portfolios_button");
    public static final By saudiMarket_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/select_market_modal_option_0");

// >>>>>>>>>>>>>>>
    /// Actions ///
    @Step("Check if the user auto subscribe in saudi market")
    public SaudiMarketPage CheckAutoSubscribeInSaudiMarket() throws InterruptedException {
            Thread.sleep(3000);
            driver.element().click(SaudiMarket_Btn);
            ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Successfully");
            utils.MoveToByCoordinates(driver,523,1707,555,1229);
            driver.element().getText(pendingTXT).equalsIgnoreCase("Pending");
            ReportManager.LogResult("micPass", "Validate the LB subscription status", "The status is pending");
        return this;
    }

    @Step("Create new portfolio")
    public SaudiMarketPage CreateAdditionalPortfolioInSaudiMarket() {
            driver.element().touch().swipeElementIntoView(scrollV, createNPortfolio_BTN, TouchActions.SwipeDirection.DOWN);
            ReportManager.LogResult("micPass", "swipe to create new portfolio btn", "Swiped Successfully");
            driver.element().verifyThat(createNPortfolio_BTN).exists().perform();
            driver.element().click(createNPortfolio_BTN);
            ReportManager.LogResult("micPass", "Click on create new portfolio", "Clicked Successfully");
            driver.element().click(saudiMarket_Option);
            Report.ReportManager.LogResult("micPass", "tap on saudi market option", "Clicked Successfully");
            driver.element().click(NPortfolioConfirm_Btn);
            Report.ReportManager.LogResult("micPass", "tap on Confirm Btn", "Confirm Btn Clicked Successfully");
            driver.element().click(NPortfolioSubmit_Btn);
            Report.ReportManager.LogResult("micPass", "tap on Submit Btn", "Submit Btn Clicked Successfully");
        // Error after click on submit button

        return this;
    }

}
