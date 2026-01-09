package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
//import org.openqa.selenium.devtools.v127.indexeddb.model.Key;

import java.util.HashMap;
import java.util.Map;

public class Personal_Info {
    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Personal_Info(SHAFT.GUI.WebDriver driver) {

        this.driver = driver;
    }


    ////// locators //////
    private final By personal_Info = By.id("com.alrajhicapital:id/settings_accordions_0_0");
    private final By Name = By.xpath("//android.widget.TextView[@text=\"Name\"]");
    private final By Surname = By.xpath("//android.widget.TextView[@text=\"Surname\"]");
    private final By CIC = By.xpath("//android.widget.TextView[@text=\"CIC\"]");
    private final By NID = By.xpath("//android.widget.TextView[@text=\"National ID / Iqama\"]");
    private final By NID_Exp = By.xpath("//android.widget.TextView[@text=\"National ID / Iqama Expiry Date\"]");
    private final By NID_Exp_up = By.id("com.alrajhicapital:id/update");
    private final By email_tag = By.xpath("//android.widget.TextView[@text='E-mail']");
    private final By email_edit = By.id("com.alrajhicapital:id/personal_information_edit_email_button");
    private final By mobile_edit = By.id("com.alrajhicapital:id/personal_information_edit_phone_number_button");
    private final By update_email = By.id("com.alrajhicapital:id/edit_email_email_input");
    private final By confirm_email = By.id("com.alrajhicapital:id/edit_email_confirm_email_input");
    private final By email_val = By.xpath("//android.widget.TextView[@text='Email Address is not valid']");
    private final By confrm_email_val = By.xpath("(//android.view.ViewGroup[@content-desc='view_item'])[18]");
    private final By save = By.id("com.alrajhicapital:id/edit_email_save_button");
    private final By OTP = By.xpath("//android.widget.TextView[@text='One-Time Password']");
    private final By back = By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By enter_mobile = By.id("com.alrajhicapital:id/change_mobile_mobile_number_input");
    private final By save_mobile = By.id("com.alrajhicapital:id/edit_mobile_save_button");
    private final By mob_OTP = By.xpath("//android.widget.TextView[@text='One-Time Password']");
    private final By KYC = By.xpath("//android.widget.TextView[@text='KYC']");
    private final By status = By.xpath("//android.widget.TextView[@text='Active']");
    private final By validfrom = By.xpath("//android.widget.TextView[@text='Valid From']");
    private final By datesaved = By.xpath("//android.widget.TextView[@text='Date Saved On']");
    private final By category = By.xpath("//android.widget.TextView[@text='Category']");


    @Step("Click on Personal_Info")
    public Personal_Info Personal_Info() throws InterruptedException {
        driver.element().click(personal_Info);
        ReportManager.LogResult("micPass", "Click on Personal_Info", "Personal_info_Page_should_display");

        return this;
    }

    @Step("verify Name")
    public Personal_Info name() throws InterruptedException {
        driver.element().isElementDisplayed(Name);
        ReportManager.LogResult("micPass", "check Name is exist", "Name_should_exist");

        return this;
    }

    @Step("verify Surname")
    public Personal_Info surname() throws InterruptedException {
        driver.element().isElementDisplayed(Surname);
        ReportManager.LogResult("micPass", "check surname is exist", "surname_should_exist");

        return this;
    }

    @Step("verify CIC")
    public Personal_Info CIC() throws InterruptedException {
        driver.element().isElementDisplayed(CIC);
        ReportManager.LogResult("micPass", "check CIC is exist", "CIC_should_exist");

        return this;
    }

    @Step("verify NID")
    public Personal_Info NID() throws InterruptedException {
        driver.element().isElementDisplayed(NID);
        ReportManager.LogResult("micPass", "check NID is exist", "NID_should_exist");

        return this;
    }

    @Step("verify NID_Exp")
    public Personal_Info NID_Exp() throws InterruptedException {
        driver.element().isElementDisplayed(NID_Exp);
        ReportManager.LogResult("micPass", "check NID_Exp is exist", "NID_Exp_should_exist");

        return this;
    }

    @Step("verify NID_upto")
    public Personal_Info NID_upto() throws InterruptedException {
        driver.element().isElementDisplayed(NID_Exp_up);
        ReportManager.LogResult("micPass", "check NID_upto is exist", "NID_upto_should_exist");

        return this;
    }

    @Step("Click on email_edit")
    public Personal_Info email_edit() throws InterruptedException {
        driver.element().click(email_edit);
        ReportManager.LogResult("micPass", "Click on email_edit", "email_edit_Page_should_display");

        return this;
    }

    @Step("Click on validate_email")
    public Personal_Info validate_email_edit() throws InterruptedException {
        try {
            // Thread.sleep(2000);
            utils.waitForElementToPresent(driver, update_email, 5);
            driver.element().clear(update_email);
            // Thread.sleep(3000);

            driver.element().typeAppend(update_email, "Invalidemail");
            //   Thread.sleep(2000);
            utils.waitForElementToPresent(driver, update_email, 5);
            driver.touch().tap(update_email);
            Thread.sleep(3000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(991, 2097)).perform();

            String val_email = driver.element().getText(email_val);
            if (val_email.equalsIgnoreCase("Email Address is not valid")) {
                ReportManager.LogResult("micPass", "validate_email_after_enter_invalid_email_format", "validation erroe as expected");
            } else {
                ReportManager.LogResult("micFail", "validate_email_after_enter_invalid_email_format", "validation erroe is not as expected");
            }
            driver.element().clear(update_email);
            driver.element().type(update_email, "ghj@dfg.com");
            driver.element().clear(confirm_email);
            driver.element().type(confirm_email, "ghj@dfg.com");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Personal_Info",
                    "To validate the functionality of personal Information /n" + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click on Save_email")
    public Personal_Info click_email_save() throws InterruptedException {
        driver.element().click(save);
        ReportManager.LogResult("micPass", "Click on save", "OTP should generated");

        return this;
    }

    @Step("Check_OTP_screen")
    public Personal_Info check_OTP_prompt() throws InterruptedException {
        driver.getDriver().findElement(OTP).isDisplayed();
        ReportManager.LogResult("micPass", "After_Save", "OTP screen should Prompted");
        driver.getDriver().navigate().back();
        return this;
    }

    @Step("Click_back")
    public Personal_Info back() throws InterruptedException {
        driver.element().click(back);

        return this;
    }


}
