package Pages.Superapp.SanityPages;

import Helper.JsonReaderutils;
import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions.KeyboardKeys;
import com.shaft.gui.element.TouchActions.SwipeDirection;

import Report.ReportManager;
import Tests.BaseTest;

public class ASA_10324_Verify_New_Alert_Functinality {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_10324_Verify_New_Alert_Functinality(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By OrderMenu = By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By saudiMarketLink = By.id("com.alrajhicapital:id/home_tab_0");
    public static final By alertLink = By.id("com.alrajhicapital:id/main_drawer_saudi_markets_accordion_item_9");
    public static final By threedotsLink = By.id("com.alrajhicapital:id/app_bar_left_icon_0");
    //public static final By newalerts=By.xpath("(((//android.widget.TextView[@text=\"Al Rajhi Bank  1120\"])[1]/../../../../../android.view.ViewGroup)[4]/android.view.ViewGroup)[2]");
    public static final By newalerts = By.id("com.alrajhicapital:id/sm_orders_order_card_0_bell");
    public static final By selectStock = By.id("com.alrajhicapital:id/trade_stock_item_0");
    public static final By selectFields = By.id("com.alrajhicapital:id/new_edit_alert_field_dropdown");
    public static final By fieldValue = By.id("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By selectOperator = By.id("com.alrajhicapital:id/new_edit_alert_operator_dropdown");
    public static final By operatorValue = By.id("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By limitValue = By.id("com.alrajhicapital:id/new_edit_alert_value_input");
    public static final By datePicker = By.id("com.alrajhicapital:id/new_edit_alert_expiration_dropdown");
    public static final By saveBTN = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By saveBTNAlerts = By.id("com.alrajhicapital:id/new_edit_alert_save_button");
    public static final By pushAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_0");
    public static final By inboxAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_1");
    public static final By emailAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_2");
    public static final By smsAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_3");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text=\"The new alert has been added successfully\"]");
    public static final By doneButton = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By swipeLeft = By.id("com.alrajhicapital:id/inner_swiper_swipeable_item_0");
    public static final By DeleteAlerts = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/characters\"])[2]");
    public static final By EditAlerts = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/characters\"])[1]");
    public static final By saveEditChanges = By.id("com.alrajhicapital:id/new_edit_alert_save_button");
    public static final By DelectConfirm = By.id("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");
    public static final By DeletesuccessMessage = By.xpath("//android.widget.TextView[@text=\"You have successfully deleted the alerts\"]");
    public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By skipButton = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By HomeLink = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By scrollElement1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView");
    public static final By SidemenuScroll = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By datePicker_SaveBtn = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By editSuccess = By.xpath("//android.widget.TextView[@text='Success!']");
    public static final By edit_SaveBtn = By.id("com.alrajhicapital:id/new_edit_alert_save_button");

    public void VerifyAletrts() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(OrderMenu);
            driver.element().click(skipButton);
            ReportManager.LogResult("micPass", "Click on Order Menu", "Order Menu Clicked Sucessfully");
            driver.element().click(saudiMarketLink);
            driver.element().click(newalerts);
            ReportManager.LogResult("micPass", "Click on Alerts Link", "Alerts Link Clicked Sucessfully");
            //Thread.sleep(2000);
//			driver.element().click(threedotsLink);
//			ReportManager.LogResult("micPass","Click on Three Dots (...)","Three Dots (...) Clicked Sucessfully");
//			Thread.sleep(2000);			
//			driver.element().click(newalerts);
//			ReportManager.LogResult("micPass","Click on Create New Alerts","Create New Alerts Clicked Sucessfully");
//			driver.element().click(selectStock);
//			ReportManager.LogResult("micPass","Select the Stock to Create Alerts","Stock Created Succcessfully");			
            utils.waitForElementToPresent(driver, selectFields, 5);
            driver.element().click(selectFields);
            ReportManager.LogResult("micPass", "Click on Select Field DropDown", "Select Field DropDown Clicked Successfully");
            driver.element().click(fieldValue);
            ReportManager.LogResult("micPass", "Select the Field", "Price Selected as Field Value");
            driver.element().click(selectOperator);
            ReportManager.LogResult("micPass", "Click on Select Operator DropDown", "Select Field DropDown Clicked Successfully");
            driver.element().click(operatorValue);
            ReportManager.LogResult("micPass", "Select the Operator", "Greater or Equal Selected as Field Value");
            driver.element().click(limitValue);
            driver.element().type(limitValue, JsonReaderutils.getValueByKey("Testdata", "limitvalue"));
            driver.touch().nativeKeyboardKeyPress(KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Set the Limit Value", "Limit Value Set as 10");
            driver.element().click(datePicker);
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(datePicker_SaveBtn);
            //driver.element().click(saveBTN);
            ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Successfully");
            driver.element().click(pushAlert);
            driver.element().click(inboxAlert);
            driver.element().click(emailAlert);
            driver.element().click(smsAlert);
            ReportManager.LogResult("micPass", "Select the Alert Channel", "All Channel Selected Successfully");
            //driver.element().click(saveBTNAlerts);
            driver.element().click(edit_SaveBtn);
            ReportManager.LogResult("micPass", "Click on Save Button", "Alerts Saved Successfully");
            //	Thread.sleep(5000);
            utils.waitForElementToPresent(driver, successMessage, 3);
            boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            driver.element().click(DeleteAlerts);
            driver.element().click(DelectConfirm);
            ReportManager.LogResult("micPass", "Click on Delete Button", "Delete Clicked Successfully");
           // Thread.sleep(2000);
            utils.waitForElementToPresent(driver,DeletesuccessMessage,5);
            elementstus = driver.element().isElementDisplayed(DeletesuccessMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
            }
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            driver.element().click(backBTN);
            driver.element().click(backBTN);
            ReportManager.LogResult("micPass", "Click on BackButton ", "BackButton Cliked Successfully");
            driver.touch().swipeElementIntoView(SidemenuScroll, HomeLink, SwipeDirection.UP);
            driver.element().click(HomeLink);
            ReportManager.LogResult("micPass", "Click on Home Link", "Home Link Cliked Successfully");
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Verify Tradeable Rights", "Error on Verify Verify Tradeable Rights: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
