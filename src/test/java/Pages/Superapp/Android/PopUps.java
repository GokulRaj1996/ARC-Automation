package Pages.Superapp.Android;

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



    ////////// Actions //////////

    @Step("Click on Skip")
    public PopUps clickOnExploreSkipBTN(){
        driver.element().verifyThat(exploreSkipBTN).exists().perform();
        driver.touch().tap(exploreSkipBTN);
        Report.ReportManager.LogResult("micPass","tap on Skip Button in the explore our new app popUp","Skip button Clicked Successfully");
        return this;
    }


}
