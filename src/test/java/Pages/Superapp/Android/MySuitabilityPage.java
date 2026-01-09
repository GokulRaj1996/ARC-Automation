package Pages.Superapp.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class MySuitabilityPage {
    private SHAFT.GUI.WebDriver driver;

    public MySuitabilityPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////

    private final By editSaveBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_suitability_edit_save_button");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");

    private By questions(int index) {
        return AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/if_suitability_step_question_" + String.valueOf(index) + "_dropdown\"])[2]");
    }

    private By answers(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/radio_button_sheet_container_" + String.valueOf(index));
    }

    //////////// Actions //////////////

    @Step("edit questions")
    public MySuitabilityPage editQuestions() {
        driver.touch().tap(editSaveBtn)
                .tap(questions(0))
                .tap(answers(6))
                .tap(questions(2))
                .tap(answers(7))
                .tap(editSaveBtn);
        ReportManager.LogResult("micPass", "edit suitability questions", "edited Successfully");
        return this;
    }
    @Step("verify success sheet")
    public MySuitabilityPage verifySuccessTxt() {
        driver.element().verifyThat(successTxt).exists().perform();
        driver.touch().tap(okBtn);
        ReportManager.LogResult("micPass", "verify edit suitability", "verified Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

}


