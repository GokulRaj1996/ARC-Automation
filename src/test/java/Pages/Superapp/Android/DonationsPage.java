package Pages.Superapp.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

public class DonationsPage {
    private SHAFT.GUI.WebDriver driver;

    public DonationsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////

    private final By donationDomain = By.id("com.alrajhicapital:id/ehsan_donation_input");
    private final By donateWithApplePay = By.id("Donate with Apple Pay");
    private final By donateBtn = By.id("com.alrajhicapital:id/donate");
    private final By confirmBtn =By.id("com.alrajhicapital:id/btn_confirm");
    private final By amountInput = By.id("com.alrajhicapital:id/custom_amount");
    private By domains(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_share_download_option_radio_"+String.valueOf(index));
    }
    private By amountValues(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/ehsan_dontaion_option_"+String.valueOf(index));
    }

    //////////// Actions //////////////

    @Step("click on Ehsan donations")
    public DonationsPage clickOnEhsanDonations() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(210, 185))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(2))).perform();
        ReportManager.LogResult("micPass", "click on Ehsan donations", "clicked Successfully");
        return this;
    }
    @Step("select domain")
    public DonationsPage selectDomain() throws InterruptedException {
        Thread.sleep(3000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(200, 285))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(4))).perform();
        driver.touch().tap(domains(0));
        ReportManager.LogResult("micPass", "click on domain drop down", "clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }
    @Step("select amount")
    public DonationsPage selectAmount() {
        driver.touch().tap(amountValues(0));
        ReportManager.LogResult("micPass", "select amount", "amount selected Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }
    @Step("click on donate btn")
    public DonationsPage clickOnDonateBtn() {
        driver.touch().tap(donateBtn).tap(confirmBtn);
        ReportManager.LogResult("micPass", "click on donate btn", "btn clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }
    @Step("verify Ehsan donation")
    public DonationsPage verifyEhsanDonate() {
        driver.element().verifyThat(donateWithApplePay).exists().perform();
        ReportManager.LogResult("micPass", "verify Ehsan donation", "verified Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }


}


