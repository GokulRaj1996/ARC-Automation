package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static Tests.BaseTest.portfolioName;

public class PortfolioPreferences {
    private SHAFT.GUI.WebDriver driver;

    public PortfolioPreferences(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By saudiMarket = AppiumBy.accessibilityId("com.alrajhicapital:id/prefered_product_0");
    private final By feedbackSheet = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_text");
    private final By doneBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");

    private final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By save = AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_preferences_save_button_0");

    private By preferredPortfolio(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_preferences_preferred_portfolio_radio_"+index);
    }
    private By disableToggle(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/portfolio_preferences_disable_portfolio_toggle_"+String.valueOf(index));
    }

    //////////// Actions //////////////

    @Step("select preferred portfolio")
    public PortfolioPreferences selectPreferredPortfolio() {
        driver.element().verifyThat(preferredPortfolio(0)).exists().perform();
        driver.element().click(preferredPortfolio(0));
        portfolioName = driver.element().get().domAttribute(preferredPortfolio(0),"label");
        if(!driver.getDriver().findElement(save).isEnabled()){
            driver.element().click(preferredPortfolio(1));
            portfolioName = driver.element().get().domAttribute(preferredPortfolio(1),"label");
        }
        ReportManager.LogResult("micPass", "portfolio", "portfolio is Selected");
        driver.element().click(save);
        ReportManager.LogResult("micPass", "save", "Save Button is Clicked ");
        driver.element().verifyThat(successTxt).text().isEqualTo("Portfolio preferences saved successfully");
        driver.element().verifyThat(doneBtn).exists().perform();
        driver.touch().tap(doneBtn);
        ReportManager.LogResult("micPass", "verify on update preferences", "verified");
        return this;
    }
    @Step("verify On Portfolios")
    public PortfolioPreferences verifyOnPortfolios(int index) {
        driver.element().verifyThat(preferredPortfolio(index)).exists().perform();
        ReportManager.LogResult("micPass", "verify On Portfolios", "btn clicked Successfully");
        return this;
    }
    @Step("Click on Saudi Market Product")
    public PortfolioPreferences clickOnSaudiMarket() {
        driver.element().verifyThat(saudiMarket).exists().perform();
        driver.touch().tap(saudiMarket);
        ReportManager.LogResult("micPass", "Click on Saudi Market Product", "btn clicked Successfully");
        return this;
    }
    @Step("Click on disable toggle")
    public PortfolioPreferences clickOnDisableToggle(int index) throws InterruptedException {
        driver.element().verifyThat(disableToggle(index)).exists().perform();

        utils.tapByLocation(driver,disableToggle(index));
        ReportManager.LogResult("micPass", "Click on disable toggle", "btn clicked Successfully");
        return this;
    }
    @Step("verify on error message")
    public PortfolioPreferences verifyOnErrorMessage() throws InterruptedException {
        driver.element().verifyThat(feedbackSheet).exists().perform();
        driver.element().verifyThat(feedbackSheet).text().isEqualTo("Kindly note that only portfolios with zero balance can be hidden");
        Thread.sleep(4000);
        driver.element().click(okBtn);
        ReportManager.LogResult("micPass", "verify on error message", "verified Successfully");
        return this;
    }



}


