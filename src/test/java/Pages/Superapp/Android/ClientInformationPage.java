package Pages.Superapp.Android;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ClientInformationPage {
    private final SHAFT.GUI.WebDriver driver;
    public ClientInformationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By settings = AppiumBy.accessibilityId("com.alrajhicapital:id/settings");

    /// Actions ///
    @Step("Click on Settings button")
    public ClientInformationPage clickOnSettingsBtn(){
        driver.touch().tap(settings);
        ReportManager.LogResult("micPass","tap on Settings Btn","Settings Btn Clicked Successfully");
        return this;
    }

}
