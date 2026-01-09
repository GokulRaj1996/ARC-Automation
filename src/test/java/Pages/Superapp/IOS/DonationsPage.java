package Pages.Superapp.IOS;

import Helper.utils;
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

    private final By ehsanDonation_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/ehsan_donation_item");
    private final By donationDomain = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"Select donation domain\"]");
    //XCUIElementTypeOther[@name="Select donation domain"]
    private final By donateWithApplePay = AppiumBy.accessibilityId("Donate with Apple Pay");
    private final By donateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/donate");
    private final By confirmBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By amountInput = AppiumBy.accessibilityId("com.alrajhicapital:id/custom_amount");
    private By domains(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_share_download_option_"+ index);
    }
    private By amountValues(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/ehsan_dontaion_option_"+String.valueOf(index));
    }

    //////////// Actions //////////////

    @Step("click on Ehsan donations")
    public DonationsPage clickOnEhsanDonation() {
       driver.element().verifyThat(ehsanDonation_btn).exists().perform();
       driver.element().click(ehsanDonation_btn);
        ReportManager.LogResult("micPass", "click on Ehsan donations", "clicked Successfully");
        return this;
    }
    @Step("click on Ehsan donations domain")
    public DonationsPage clickOnEhsanDonationDomain() throws InterruptedException {
        //utils.waitForElementToPresent(driver,donationDomain,30);
       /*driver.element().verifyThat(donationDomain).exists().perform();
        utils.tapByLocation(driver,donationDomain);*/
        Thread.sleep(3000);
        utils.tapByLocation(driver,207,287);
        ReportManager.LogResult("micPass", "click on Ehsan donations domain", "clicked Successfully");
        return this;
    }
    @Step("select domain")
    public DonationsPage selectDomain() throws InterruptedException {
        driver.touch().tap(domains(0));
        ReportManager.LogResult("micPass", "click on domain drop down", "clicked Successfully");
        return this;
    }
    @Step("select amount")
    public DonationsPage selectAmount() {
        driver.touch().tap(amountValues(0));
        ReportManager.LogResult("micPass", "select amount", "amount selected Successfully");
        return this;
    }
    @Step("click on donate btn")
    public DonationsPage clickOnDonateBtn() {
        driver.touch().tap(donateBtn).tap(confirmBtn);
        ReportManager.LogResult("micPass", "click on donate btn", "btn clicked Successfully");
        return this;
    }
    @Step("verify Ehsan donation")
    public DonationsPage verifyEhsanDonate() {
        driver.element().verifyThat(donateWithApplePay).exists().perform();
        ReportManager.LogResult("micPass", "verify Ehsan donation", "verified Successfully");
        return this;
    }


}


