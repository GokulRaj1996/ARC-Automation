package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ShariahList {
    private SHAFT.GUI.WebDriver driver;
    ReportManager reportManager;

    public ShariahList(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// ///////// Locators /////////////
    private final By tasiViewBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/shariah_lb_item_0");
    private final By nomucViewBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/shariah_lb_item_1");
    private final By usaViewBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/shariah_ib_item_0");
    private final By gccViewBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/shariah_ib_item_1");
    private final By otherViewBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/shariah_ib_item_2");

    /// ///////// Actions //////////////

    @Step("clickOnEmptyArea")
    public ShariahList clickOnEmptyArea() throws InterruptedException {
        utils.tapByLocation(driver,183,263);
        ReportManager.LogResult("micPass", "clickOnEmptyArea", "verified Successfully");
        return this;
    }
    @Step("verifyOnTasiList")
    public ShariahList verifyOnTasiList() throws InterruptedException {
        driver.element().verifyThat(tasiViewBtn).exists().perform();
        driver.touch().tap(tasiViewBtn);
        new TopBar(driver).clickOnDownloadBtn();
        clickOnEmptyArea();
        new TopBar(driver).clickOnBackBtn();
        ReportManager.LogResult("micPass", "verifyOnTasiList", "verified Successfully");
        return this;
    }

    @Step("verifyOnNomucList")
    public ShariahList verifyOnNOMUCList() throws InterruptedException {
        driver.element().verifyThat(nomucViewBtn).exists().perform();
        driver.touch().tap(nomucViewBtn);
        new TopBar(driver).clickOnDownloadBtn();
        clickOnEmptyArea();
        new TopBar(driver).clickOnBackBtn();
        reportManager.LogResult("micPass", "verifyOnNOMUCList", "verified Successfully");
        return this;
    }

    @Step("verifyOnUSAList")
    public ShariahList verifyOnUSAList() throws InterruptedException {
        driver.element().verifyThat(usaViewBtn).exists().perform();
        driver.touch().tap(usaViewBtn);
        new TopBar(driver).clickOnDownloadBtn();
        clickOnEmptyArea();
        new TopBar(driver).clickOnBackBtn();
        reportManager.LogResult("micPass", "verifyOnUSAList", "verified Successfully");
        return this;
    }

    @Step("verifyOnGCCMENAList")
    public ShariahList verifyOnGCCMENAList() throws InterruptedException {
        driver.element().verifyThat(gccViewBtn).exists().perform();
        driver.touch().tap(gccViewBtn);
        new TopBar(driver).clickOnDownloadBtn();
        clickOnEmptyArea();
        new TopBar(driver).clickOnBackBtn();
        reportManager.LogResult("micPass", "verifyOnGCCMENAList", "verified Successfully");
        return this;
    }

    @Step("verifyOnOtherInternationalList")
    public ShariahList verifyOnOtherInternationalList() throws InterruptedException {
        driver.element().verifyThat(otherViewBtn).exists().perform();
        driver.touch().tap(otherViewBtn);
        new TopBar(driver).clickOnDownloadBtn();
        clickOnEmptyArea();
        new TopBar(driver).clickOnBackBtn();
        reportManager.LogResult("micPass", "verifyOnOtherInternationalList", "verified Successfully");
        return this;
    }


}


