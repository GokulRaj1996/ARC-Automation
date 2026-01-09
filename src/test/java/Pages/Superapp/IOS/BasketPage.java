package Pages.Superapp.IOS;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class BasketPage {
    private SHAFT.GUI.WebDriver driver;

    public BasketPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    //////////// Locators /////////////
    private final By basketDate = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_expiry_date_dropdown");
    private final By todayDateBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_select_today_button_text");
    private final By editBasket_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button");
    private final By successEditMssg = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_title");
    private final By ok_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By createBaskte = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_basket_screen_create_new_basket_button");
    private final By Basketname =AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_basket_name_input");
    private final By checkbox =AppiumBy.accessibilityId("com.alrajhicapital:id/create_edit_new_basket_basket_condition_checkbox");
    //////////// Actions //////////////

    @Step("Select a createBasket")
    public BasketPage createBasket() {
        driver.element().verifyThat(basketDate).exists().perform();
        driver.element().click(basketDate);
        // driver.touch().tap(basketDate);
        Report.ReportManager.LogResult("micPass", "Select a date", "selected Successfully");
        return this;
    }
    @Step("Select a createBasket")
    public BasketPage Basketname() {
        driver.element().verifyThat(Basketname).exists().perform();
        driver.element().click(Basketname);
        // driver.touch().tap(basketDate);
        Report.ReportManager.LogResult("micPass", "Select a date", "selected Successfully");
        return this;
    }

    @Step("Select a createBasket")
    public BasketPage clickcheckbox() {
        driver.element().verifyThat(checkbox).exists().perform();
        driver.element().click(checkbox);
        // driver.touch().tap(basketDate);
        Report.ReportManager.LogResult("micPass", "Select a date", "selected Successfully");
        return this;
    }

    @Step("Select a date")
    public BasketPage selectBasketDate() {
        driver.element().verifyThat(basketDate).exists().perform();
        driver.element().click(basketDate);
       // driver.touch().tap(basketDate);
        Report.ReportManager.LogResult("micPass", "Select a date", "selected Successfully");
        return this;
    }

    @Step("click on Today date")
    public BasketPage selectTodayDate() {
        driver.element().verifyThat(todayDateBtn).exists().perform();
        driver.element().click(todayDateBtn);
        Report.ReportManager.LogResult("micPass", "click on Today date", "selected Successfully");
        return this;
    }
   @Step("click on edit basket")
    public BasketPage clickOnEditBasket() {
       driver.element().verifyThat(editBasket_BTN).exists().perform();
       driver.touch().tap(editBasket_BTN);
        Report.ReportManager.LogResult("micPass", "click on edit basket", "clicked Successfully");
        return this;
    }
   @Step("Validate the success message after editing the basket")
    public BasketPage validateSuccessEditMssg() {
        driver.element().verifyThat(successEditMssg).text().equalsIgnoringCaseSensitivity("The basket has been successfully edit.");
        Report.ReportManager.LogResult("micPass", "Validate the success message after editing the basket", "Validated Successfully");
        return this;
    }
  @Step("Click OK")
    public BasketPage clickOk() {
driver.element().click(ok_BTN);
        Report.ReportManager.LogResult("micPass", "click ok", "clicked Successfully");
        return this;
    }


}


