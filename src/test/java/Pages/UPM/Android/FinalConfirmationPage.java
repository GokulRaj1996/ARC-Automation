package Pages.UPM.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class FinalConfirmationPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public FinalConfirmationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By personalProfile_Tab = By.id("com.alrajhicapital:id/mainSection_Buttonpersonal_profile");
    private final By workInformation_Tab = By.id("com.alrajhicapital:id/mainSection_Buttonwork_information");
    private final By editPersonal_BTN = By.id("com.alrajhicapital:id/final_conformation_step_section_headerpersonal_info");
    private final By editWorkInfo_BTN = By.id("com.alrajhicapital:id/final_conformation_step_section_headeroccupation_details");

    /// Actions ///
    @Step("Click ON Personal Profile")
    public FinalConfirmationPage clickOnPersonalProfileTab() {

        driver.element().verifyThat(personalProfile_Tab).exists().perform();
        driver.element().click(personalProfile_Tab);
        Report.ReportManager.LogResult("micPass", "Expand Personal Profile", "Expanded");

        return this;
    }

    @Step("Click ON Work Information")
    public FinalConfirmationPage clickOnWorkInformation() {

        driver.element().verifyThat(workInformation_Tab).exists().perform();
        driver.element().click(workInformation_Tab);
        Report.ReportManager.LogResult("micPass", "Expand Personal Profile", "Expanded");

        return this;
    }


    @Step("Click on edit btn")
    public FinalConfirmationPage clickOnEditBtn(String screenName) {
        if (screenName.equalsIgnoreCase("PersonalProfile")) {
            driver.element().verifyThat(editPersonal_BTN).exists().perform();
            driver.element().click(editPersonal_BTN);
        } else if (screenName.equalsIgnoreCase("WorkInfo")) {
            driver.element().verifyThat(editWorkInfo_BTN).exists().perform();
            driver.element().click(editWorkInfo_BTN);

        }
        Report.ReportManager.LogResult("micPass", "Click on edit btn", "Clicked");

        return this;
    }


}
