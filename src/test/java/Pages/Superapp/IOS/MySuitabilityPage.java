package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import java.util.Random;

import static java.lang.Math.random;

public class MySuitabilityPage {
    private SHAFT.GUI.WebDriver driver;

    public MySuitabilityPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////

    private final By editSaveBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/if_suitability_edit_save_button");
    private final By editSaveTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/if_suitability_edit_save_button_text");
    private final By successTxt = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
//    private final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/ok");
    private final By okBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_1");

    private By questions(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_suitability_step_question_" + String.valueOf(index) + "_dropdown");
    }

    private By answers(int index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/radio_button_sheet_container_" + String.valueOf(index));
    }

    //////////// Actions //////////////

    @Step("edit questions")
    public MySuitabilityPage editQuestions() throws InterruptedException {
        Random random = new Random();
        driver.touch().tap(editSaveBtn);
                /*.tap(questions(random.nextInt(3) + 1))
                .tap(answers(random.nextInt(2) + 1))
                .tap(questions(random.nextInt(3) + 1))
                .tap(answers(random.nextInt(2) + 1))
        .tap(editSaveBtn)*/
        utils.tapOnElement(driver,editSaveTxt,4);
        ReportManager.LogResult("micPass", "edit suitability questions", "edited Successfully");
        return this;
    }
    @Step("verify success sheet")
    public MySuitabilityPage verifySuccessTxt() {
        driver.element().verifyThat(successTxt).exists().perform();
        driver.touch().tap(okBtn);
        ReportManager.LogResult("micPass", "verify edit suitability", "verified Successfully");
        return this;
    }

}


