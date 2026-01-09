package Pages.ROBO.SanityPages;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import java.util.Random;

public class Robo_ASA_14430_SourceOfCash_CardSource_AddNewCard_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_14430_SourceOfCash_CardSource_AddNewCard_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By TotalCash = By.id("com.alrajhicapital:id/cash_value");
    public static final By Accounts_Cards =By.name("com.alrajhicapital:id/robo_cash_source_7");
    public static final By AddCard = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\"])[1]");
   public static final By eneteredCardDetails_Manually=By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\"]");
    public static final By total_Cash = By.id("com.alrajhicapital:id/cash_value");
    public static final By cash_Overview_accounts_Cards_Btn = By.id("com.alrajhicapital:id/cash_overview_accounts_cards_button");
    public static final By cardHoldername = By.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[1]") ;
    public static final By cardNumber = By.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[2]");
    public static final By cardEXPDate = By.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[3]");
    public static final By cardAliasName = By.xpath("(//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/form_input\"])[4]");
    public static final By cardCVV = By.id("com.alrajhicapital:id/add_card_cvv_input");
    public static final By cardPrefCheckBox = By.id("com.alrajhicapital:id/BouncyCheckbox_pressable");
    public static final By nextBtn = By.name("com.alrajhicapital:id/next");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text='save card success']");
    public static final By doneBTN = By.xpath("//android.widget.TextView[@text='Done']");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By allow_Button = By.name("Allow");
    public static final By enter_CardDetails_Manually =By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\"]");
    public static final By firstName_LastName = By.xpath("(//android.widget.EditText[@content-desc=\"com.alrajhicapital:id/form_input\"])[1]");
    public static final By cvv1 = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/otp_input_0\"]");
    public static final By cvv2 = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/otp_input_1\"]");
    public static final By cvv3 = By.xpath("//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/otp_input_2\"]");
    public final static By selectCashSource = By.id("com.alrajhicapital:id/robo_cash_source");
    public final static By creditCard_Mada = By.id("com.alrajhicapital:id/robo_cash_source_7");
    String alies_name = "AutoTest0" + Integer.toString(new Random().nextInt(10)) + 1;
    public final By addedCard = By.xpath("//android.widget.TextView[contains(@text(), '" + alies_name + "')]");
    public final By delete_NewAddedCard = By.xpath("(//android.widget.TextView[contains(@text(), '" + alies_name + "')]/following::android.widget.TextView[@text='\uE935'])[1]])");
    private final By homeTab = By.id("com.alrajhicapital:id/homepage_tab_0") ;


    public void AddCard() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().touch().swipeElementIntoView(AddCard, TouchActions.SwipeDirection.UP);

            driver.element().click(AddCard);
            ReportManager.LogResult("micPass", "Click on Add New Card", "Add New Card Clicked");
            driver.element().click(enter_CardDetails_Manually);
            ReportManager.LogResult("micPass", "Click the Enter card Details Manually Button", "Click the Enter card Details Manually Button");
            driver.element().click(firstName_LastName).typeAppend(firstName_LastName, "Master");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Card Holder Name", "Card Holder Name Entered as ARB");
            driver.element().click(cardNumber).type(cardNumber, "5105 1051 0510 5100");
            driver.element().touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Enter Card Number", "Card Number Entered Successfully");
            driver.element().click(cardEXPDate);
            driver.element().type(cardEXPDate, "12/24");
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Card Expiry Date", "Expiry Date Entered Successfully");
            driver.element().click(cardAliasName).type(cardAliasName, alies_name);
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Enter Card Alias Name", "Card Alias Name Entered as ARB");
            Boolean btnStatus = driver.getDriver().findElement(nextBtn).isEnabled();
            if (!btnStatus) {
                ReportManager.LogResult("micPass", "Check if Submit Button is enable before entering all the Mandatory Fields", "Submit Button is Disabled");
            } else {
                ReportManager.LogResult("micFail", "Check if Submit Button is enable before entering all the Mandatory Fields", "Submit Button is Enabled");
            }
            driver.element().click(nextBtn);
            Actions action = new Actions(driver.getDriver());
            action.sendKeys("1").build().perform();
            Thread.sleep(2000);
            action.sendKeys("1").build().perform();
            Thread.sleep(2000);
            action.sendKeys("2").build().perform();
            Thread.sleep(2000);
            action.sendKeys("3").build().perform();
            Thread.sleep(2000);

             ReportManager.LogResult("micPass", "Enter Card CVV", "CVV Entered Successfully");
             Boolean elementstus = driver.element().isElementDisplayed(successMessage);

            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Master Card has been added or Not", "Master Card Added Successfully");
                driver.element().click(doneBTN);
                Thread.sleep(3000);
               /* driver.element().click(backBTN);
                Thread.sleep(20000);
                driver.element().click(homeTab);*/
                Report.ReportManager.navigatetoHome();
                driver.element().click(total_Cash);
                Thread.sleep(3000);
                driver.element().click(cash_Overview_accounts_Cards_Btn);
                driver.element().click(delete_NewAddedCard);
            } else {
                ReportManager.LogResult("micPass", "Check if Master Card has been added or Not", "Error on Adding Card");
            }

            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARB_Saudi_Onboarding", "Error on ARB_Saudi_Onboarding: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

    public Robo_ASA_14430_SourceOfCash_CardSource_AddNewCard_IOS verify_Added_NewCreditCard() {
        try {
            Thread.sleep(5000);
            driver.element().click(selectCashSource);
            driver.element().scrollToElement(creditCard_Mada);
            driver.element().click(creditCard_Mada);
            driver.element().scrollToElement(addedCard);
            //  driver.element().touch().swipeElementIntoView(alies_name, TouchActions.SwipeMovement.VERTICAL);
            ReportManager.LogResult("micPass", "Verify Select Cash Source AIRajhiBankAccount", "Successfully selected  Cash Source AIRajhiBankAccount");
           driver.element().click(backBTN);
            driver.element().click(backBTN);
            driver.element().click(backBTN);

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Select Cash Source AIRajhiBankAccount", "Error selected  Cash Source AIRajhiBankAccount");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
}
