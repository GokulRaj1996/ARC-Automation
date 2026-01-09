package Pages.Superapp.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class PopUps {

    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public PopUps(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////

    private final By exploreSkipBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/skip");
    private final By loader = AppiumBy.accessibilityId("com.alrajhicapital:id/rajhi_loader_container");
    private final By loader_android = AppiumBy.id("com.alrajhicapital:id/rajhi_loader_container");


    ////////// Actions //////////

    @Step("Click on Skip")
    public PopUps clickOnExploreSkipBTN() {
        driver.element().verifyThat(exploreSkipBTN).exists().perform();
        driver.touch().tap(exploreSkipBTN);
        Report.ReportManager.LogResult("micPass", "tap on Skip Button in the explore our new app popUp", "Skip button Clicked Successfully");
        return this;
    }
    @Step("wait for loader to disappear")
    public PopUps waitForLoaderToDisappear() {
        if(BaseTest.device.equalsIgnoreCase("IOS")){
            utils.waitForElementToDisappear(driver,loader,100);
        }
        else {
            utils.waitForElementToDisappear(driver,loader_android,200);
        }
        Report.ReportManager.LogResult("micPass", "wait for loader to disappear", "Success");
        return this;
    }


}
