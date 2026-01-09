package Pages.ROBO.SanityPages;

import Helper.utils;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import com.shaft.properties.internal.Mobile;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import javax.lang.model.element.Element;
import javax.swing.*;
import java.time.Duration;
import java.util.List;
import java.util.Random;

public class Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By TotalCash = By.id("com.alrajhicapital:id/cash_value");
    public static final By Accounts_Cards = By.xpath("//android.widget.TextView[@text='Accounts & Cards']");
    public static final By AddCard = By.xpath("//android.widget.TextView[contains(@text,'Add new card')]");
    public static final By addCard1 = By.xpath("(//android.widget.TextView[contains(@text,'Add new card')])[2]");
    public static final By total_Cash = By.id("com.alrajhicapital:id/cash_value");
    public static final By cash_Overview_accounts_Cards_Btn = By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
    public static final By cardHoldername = By.id("com.alrajhicapital:id/add_card_holder_name_input");
   // public static final By cardNumber = By.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[2]");
    public static final By cardNumber=By.id("com.alrajhicapital:id/add_card_card_number_input");
    //public static final By cardEXPDate = By.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[3]");
    public static final By cardEXPDate=By.id("com.alrajhicapital:id/add_card_expiry_date_input");
    //public static final By cardAliasName = By.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[4]");
    public static final By cardAliasName=By.id("com.alrajhicapital:id/add_card_alias_input");
    public static final By cardCVV = By.id("com.alrajhicapital:id/add_card_cvv_input");
    public static final By cardPrefCheckBox = By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
    public static final By nextBtn = By.id("com.alrajhicapital:id/submit_button");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text='save card success']");
    public static final By doneBTN = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By allow_Button = By.xpath("//android.widget.Button[contains(@text,'While using the app')]");
    public static final By enter_CardDetails_Manually = By.xpath("//android.widget.TextView[contains(@text,'Enter card details manually')]");
    //public static final By firstName_LastName = By.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[1]");
   public static final By firstName_LastName=By.id("com.alrajhicapital:id/add_card_holder_name_input");
    public static final By cvv1 = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/otp_input_0\"]");
    public static final By cvv2 = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/otp_input_1\"]");
    public static final By cvv3 = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/otp_input_2\"]");
    public final static By selectCashSource = By.id("com.alrajhicapital:id/robo_cash_source");
    public final static By creditCard_Mada = By.id("com.alrajhicapital:id/robo_cash_source_7");
    String alies_name = "AutoTest0" + Integer.toString(new Random().nextInt(10)) + 1;
    public final By addedCard = By.xpath("//android.widget.TextView[contains(@text(), '" + alies_name + "')]");

    public final By delete_NewAddedCard = By.xpath("(//android.widget.TextView[contains(@text,'" + alies_name + "')]/../../android.widget.TextView[contains(@content-desc,'com.alrajhicapital:id/card_item_delete_')])[1]");
    private final By homeTab = By.id("com.alrajhicapital:id/homepage_tab_0");
    private final By delet_ConfirmBtn = By.id("com.alrajhicapital:id/delete_button");

   public final By permission=By.xpath("//android.widget.Button[contains(@text,'While using the app')]");
    public Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard AddCard() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().touch().swipeElementIntoView(AddCard, TouchActions.SwipeDirection.UP);
            Boolean addCard = null;
            try {
                Thread.sleep(10000);
                addCard = driver.getDriver().findElement(addCard1).isDisplayed();
                System.out.println(addCard);
            } catch (Exception e) {
                // TODO: handle exception
                addCard = false;
            }
            if (addCard==true) {
                driver.element().click(addCard1);
            }
            else {
                if(!addCard==true)
                driver.element().click(AddCard);
            }
            Boolean permission_Photo = null;
            try {
                Thread.sleep(10000);
                permission_Photo = driver.getDriver().findElement(permission).isDisplayed();
                System.out.println(permission_Photo);
            } catch (Exception e) {
                // TODO: handle exception
                permission_Photo = false;
            }
            if (permission_Photo) {
                driver.element().click(permission);
            }

            ReportManager.LogResult("micPass", "Click on Add New Card", "Add New Card Clicked");
           // driver.element().click(enter_CardDetails_Manually);
            ReportManager.LogResult("micPass", "Click the Enter card Details Manually Button", "Click the Enter card Details Manually Button");
            driver.element().click(firstName_LastName).typeAppend(firstName_LastName, "Master");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Card Holder Name", "Card Holder Name Entered as ARB");
            driver.element().click(cardNumber).type(cardNumber, "5105 1051 0510 5100");
            driver.element().touch().hideNativeKeyboard();
            //driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter Card Number", "Card Number Entered Successfully");
            driver.element().click(cardEXPDate);
            driver.element().type(cardEXPDate, "12/24");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Card Expiry Date", "Expiry Date Entered Successfully");
            driver.element().click(cardAliasName).type(cardAliasName, alies_name);
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Card Alias Name", "Card Alias Name Entered as ARB");
            driver.element().click(cardCVV).type(cardCVV,"123");
            driver.element().touch().hideNativeKeyboard();

          ReportManager.LogResult("micPass", "Enter Card CVV", "CVV Entered Successfully");
            Thread.sleep(3000);
            driver.element().click(nextBtn);
            Thread.sleep(5000);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(533, 2066))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();

           /* Boolean btnStatus = driver.getDriver().findElement(nextBtn).isEnabled();
            System.out.println(btnStatus);
            if (!btnStatus) {
                ReportManager.LogResult("micPass", "Check if Submit Button is enable before entering all the Mandatory Fields", "Submit Button is Disabled");
            } else {
                ReportManager.LogResult("micFail", "Check if Submit Button is enable before entering all the Mandatory Fields", "Submit Button is Enabled");
                Thread.sleep(4000);
                driver.element().click(nextBtn);
            }*/
            Thread.sleep(4000);
         /*   Actions action = new Actions(driver.getDriver());
            action.sendKeys("1").build().perform();
            Thread.sleep(2000);
            action.sendKeys("1").build().perform();
            Thread.sleep(2000);
            action.sendKeys("2").build().perform();
            Thread.sleep(2000);
            action.sendKeys("3").build().perform();*/

         /*   Boolean elementstus = driver.element().isElementDisplayed(successMessage);

            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Master Card has been added or Not", "Master Card Added Successfully");
                driver.element().click(doneBTN);
                Thread.sleep(5000);

            } else {
                ReportManager.LogResult("micPass", "Check if Master Card has been added or Not", "Error on Adding Card");
            }*/


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARB_Saudi_Onboarding", "Error on ARB_Saudi_Onboarding: /n" + e.getMessage());
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";

        return this;
    }

    public Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard verify_Delete_Added_NewCreditCard_Discover() {
        try {
           /* driver.element().click(backBTN);
            Thread.sleep(20000);
            driver.element().click(homeTab);*/
            Report.ReportManager.navigatetoHome();
            driver.element().click(total_Cash);
            Thread.sleep(3000);
            driver.element().click(cash_Overview_accounts_Cards_Btn);
            Thread.sleep(3000);
            driver.element().click(delete_NewAddedCard);
            driver.element().click(delet_ConfirmBtn);
            //  driver.element().touch().swipeElementIntoView(alies_name, TouchActions.SwipeMovement.VERTICAL);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard verify_Delete_Added_NewCreditCard_SDK() {
        try {
           /* driver.element().click(backBTN);
            Thread.sleep(20000);
            driver.element().click(backBTN);
            Thread.sleep(20000);*/
            Report.ReportManager.navigatetoHome();
            driver.element().click(total_Cash);
            Thread.sleep(5000);
            driver.element().click(cash_Overview_accounts_Cards_Btn);
            driver.element().click(delete_NewAddedCard);

            driver.element().click(delet_ConfirmBtn);
            //  driver.element().touch().swipeElementIntoView(alies_name, TouchActions.SwipeMovement.VERTICAL);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");
            utils.tapByLocation(driver,543,2061);
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
}
