package Pages.UPM.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NafathPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public NafathPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By openNafath_BTN = By.id("com.alrajhicapital:id/nafath_screen_continue_button");



    /// Actions ///

    @Step("Click on Open Nafath App")
    public NafathPage clickOpenAccountBtn() {
            driver.touch().tap(openNafath_BTN);
            Report.ReportManager.LogResult("micPass", "tap on Open Nafath Btn", "Open Nafath Btn Clicked Successfully");

        return this;
    }


}
