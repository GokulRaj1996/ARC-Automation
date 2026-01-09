package Pages.UPM.IOS;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class FinalConfirmationPage extends BaseTest {
    private final SHAFT.GUI.WebDriver driver;

    public FinalConfirmationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// locators ///
    private final By personalProfile_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/mainSection_Buttonpersonal_profile");
    private final By workInformation_Tab = AppiumBy.accessibilityId("com.alrajhicapital:id/mainSection_Buttonwork_information");
    private final By personalInfo_Edit_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/final_conformation_step_section_headerpersonal_info");
    private final By workInfo_Edit_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/final_conformation_step_section_headeroccupation_details");
    private final By edit_BTN = AppiumBy.accessibilityId("Edit");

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
    public FinalConfirmationPage clickOnEditBtn() {
            driver.element().verifyThat(edit_BTN).exists().perform();
            driver.element().click(edit_BTN);
            Report.ReportManager.LogResult("micPass", "Click on edit btn", "Clicked");
        return this;
    }
    @Step("Click on edit btn")
    public FinalConfirmationPage clickOnPersonalInfoEditBtn() {
            driver.element().click(personalInfo_Edit_btn);
            Report.ReportManager.LogResult("micPass", "Click on edit btn", "Clicked");
        return this;
    }
    @Step("Click on edit btn")
    public FinalConfirmationPage clickOnWorkInfoEditBtn() {
            driver.element().click(workInfo_Edit_btn);
            Report.ReportManager.LogResult("micPass", "Click on edit btn", "Clicked");
        return this;
    }


}
