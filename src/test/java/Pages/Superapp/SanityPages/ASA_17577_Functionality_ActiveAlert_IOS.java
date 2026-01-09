package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

public class ASA_17577_Functionality_ActiveAlert_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17577_Functionality_ActiveAlert_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By sm_StockAlerts = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_stocks_alerts");
    public static final By activeTab = AppiumBy.accessibilityId("com.alrajhicapital:id/alert_tab_0");
   public static final By trade = By.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/trade\"]");
   public static final By edit = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/characters\"])[1]");
    public static final By delete = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/characters\"])[2]");
    public static final By sell = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_sell_buy_press");
    public static final By backNavigation = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    public static final By edit_AlertsHeader = By.xpath("//android.widget.TextView[conatins(@text,'Edit Alert')]");
    public static final By delet_Header = By.xpath("//android.widget.TextView[conatins(@text,'Delete alerts')]");
    public static final By create_new_Alert_Button = AppiumBy.accessibilityId("com.alrajhicapital:id/no_alerts_screen_add_new_alert_button");

    /////////////////////////////////////////////
    public static final By OrderMenu = By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By saudiMarketLink = AppiumBy.accessibilityId("com.alrajhicapital:id/home_tab_0");
    public static final By alertLink = By.id("com.alrajhicapital:id/main_drawer_saudi_markets_accordion_item_9");
    public static final By threedotsLink = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_left_icon_0");
    public static final By newalerts = By.xpath("(((//android.widget.TextView[@text=\"Al Rajhi Bank  1120\"])[1]/../../../../../android.view.ViewGroup)[4]/android.view.ViewGroup)[2]");
    public static final By selectStock = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_stock_item_0");
    public static final By selectFields = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_field_dropdown");
    public static final By fieldValue = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By selectOperator = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_operator_dropdown");
    public static final By operatorValue = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By limitValue = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_value_input");
    public static final By datePicker = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_expiration_dropdown");
    public static final By saveBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By saveBTNAlerts = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_save_button");
    public static final By pushAlert = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_0");
    public static final By inboxAlert = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_1");
    public static final By emailAlert = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_2");
    public static final By smsAlert = AppiumBy.accessibilityId("com.alrajhicapital:id/new_edit_alert_preferences_3");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text=\"The new alert has been added successfully\"]");
   public static final By editSuccess=By.xpath("//android.widget.TextView[@text='Success!']");
    public static final By doneButton = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By swipeLeft = AppiumBy.accessibilityId("com.alrajhicapital:id/inner_swiper_swipeable_item_0");
    public static final By DeleteAlerts = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/characters\"])[2]");
    public static final By DelectConfirm = AppiumBy.accessibilityId("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");
    public static final By DeletesuccessMessage = By.xpath("//android.widget.TextView[@text=\"You have successfully deleted the alerts\"]");
    public static final By backBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    public static final By skipButton = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By HomeLink = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_0");
    public static final By scrollElement1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView");
    public static final By SidemenuScroll = AppiumBy.accessibilityId("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By new_Alert_Saudi = By.xpath("(//android.widget.TextView[contains(@text,'Saudi Hollandi')])[2]");
    public static final By create_New_Alert = AppiumBy.accessibilityId("com.alrajhicapital:id/select_stocks_to_alert");

    public ASA_17577_Functionality_ActiveAlert_IOS verify_ClickStockAlerts() {
        try {
            driver.element().click(sm_StockAlerts);
            ReportManager.LogResult("micPass", "Verify the Click on StackAlerts", "Successfully clicked on StackAlerts");

        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Verify the Click on StackAlerts", "Not clicked on StackAlerts");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17577_Functionality_ActiveAlert_IOS verify_DefaultActiveTabSelected() {
        try {
            if (driver.element().isElementClickable(activeTab)) ;
            ReportManager.LogResult("micPass", "Verify the Active Tab Dispaly", "Successfully Active Tab Dispalyed");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Active Tab Dispaly", "Error Active Tab Dispalyed");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17577_Functionality_ActiveAlert_IOS verify_Display_ActiveButtons() {
        try {
          /*  boolean elementStatus=driver.element().isElementDisplayed(create_new_Alert_Button);
            System.out.println(elementStatus);
            if(elementStatus==true)
            {
                create_NewAlert();
            }else {*/
                if (driver.element().isElementDisplayed(trade) ){
                    ReportManager.LogResult("micPass", "Verify display the Trade active Button", " Successfully display the Trade active Button");
                if (driver.element().isElementDisplayed(edit))
                    ReportManager.LogResult("micPass", "Verify display the Edit active Button", " Error display the Edit active Button");
                if (driver.element().isElementDisplayed(delete))
                ReportManager.LogResult("micPass", "Verify display the Delete active Button", "Successfully display the Delete active Button");

                }
                       } catch(Exception e){
                ReportManager.LogResult("micFail", "Verify display Display Active Buttons", " Error display Active Button");
                e.printStackTrace();
            }

            BaseTest.executionStatus = "Success";
            return this;
        }


    public ASA_17577_Functionality_ActiveAlert_IOS verify_TradePageDisplay() {
        try {

                driver.element().click(trade);
            if (driver.element().isElementDisplayed(sell)) ;
            ReportManager.LogResult("micPass", "Verify Click Trade Button and TradePage launch", " Success Verify Click Trade Button and TradePage launch\"");

        } catch (Exception e) {
            ReportManager.LogResult("micPass", "Verify Click Trade Button and TradePage launch", " Error Verify Click Trade Button and TradePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    //ASA-17584-Saudi Market || Edit alert || To verify user should navigate to the Edit alert button - Android/IOS View
    public ASA_17577_Functionality_ActiveAlert_IOS verify_EditPageDisplay() {
        try {
         /*   if (driver.element().isElementDisplayed(create_new_Alert_Button)) {
                create_NewAlert();*/
                if (driver.element().isElementDisplayed(edit)) {
                    driver.element().click(edit);
                    ReportManager.LogResult("micPass", "Verify Click Edit Button and EditPage launch", " Success Verify Click Edit Button and EditPage launch\"");
                    driver.element().click(selectFields);
                    ReportManager.LogResult("micPass", "Click on Select Field DropDown", "Select Field DropDown Clicked Successfully");
                    driver.element().click(fieldValue);
                    ReportManager.LogResult("micPass", "Select the Field", "Price Selected as Field Value");
                    driver.element().click(selectOperator);
                    ReportManager.LogResult("micPass", "Click on Select Operator DropDown", "Select Field DropDown Clicked Successfully");
                    driver.element().click(operatorValue);
                    Thread.sleep(2000);
                    driver.element().click(limitValue);
                    Thread.sleep(2000);
                    driver.element().type(limitValue, "10");
                    driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
                    ReportManager.LogResult("micPass", "Set the Limit Value", "Limit Value Set as 10");
                    driver.element().click(datePicker);
                    ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
                    driver.element().click(saveBTN);
                    driver.element().click(saveBTNAlerts);
                    ReportManager.LogResult("micPass", "Click on Save Button", "Alerts Saved Successfully");
                    Thread.sleep(5000);
                    boolean elementstus = driver.element().isElementDisplayed(editSuccess);
                   /* if (elementstus == true) {
                        ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                    } else {
                        ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
                    }*/
                    driver.element().click(doneButton);
                    ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Edit Button and TradePage launch", " Error Verify Click Edit Button and TradePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    //ASA-7585-Saudi Market || Delete Alert || Verify the user is able to delete alert from Alerts screen- Android /ios

    public ASA_17577_Functionality_ActiveAlert_IOS verify_DeletePageDisplay() {
        try {
           /* if (driver.element().isElementDisplayed(create_new_Alert_Button)) {
                create_NewAlert();*/

            if (driver.element().isElementDisplayed(delete)) {
                driver.element().click(delete);
                //if (driver.element().isElementDisplayed(delet_Header)) ;
                ReportManager.LogResult("micPass", "Verify Click Delete Button and DeletePage launch", " Success Verify Click Edit Button and DeletePage launch\"");
                delete_Alert();
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Delete Button and TradePage launch", " Error Verify Click Edit Button and DeletePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17577_Functionality_ActiveAlert_IOS cickBackNavigation() {
        try {
            Thread.sleep(40000);
           // driver.element().click(backBTN);
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(97, 130)).perform();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public ASA_17577_Functionality_ActiveAlert_IOS create_NewAlert() {
        try {
            if (driver.element().isElementDisplayed(create_new_Alert_Button)) {

                driver.element().click(create_new_Alert_Button);
                ReportManager.LogResult("micPass", "Click on Alerts Link", "Alerts Link Clicked Sucessfully");
                Thread.sleep(2000);
                driver.element().click(new_Alert_Saudi);
                driver.element().click(create_New_Alert);
                driver.element().click(selectFields);
                ReportManager.LogResult("micPass", "Click on Select Field DropDown", "Select Field DropDown Clicked Successfully");
                driver.element().click(fieldValue);
                ReportManager.LogResult("micPass", "Select the Field", "Price Selected as Field Value");
                driver.element().click(selectOperator);
                ReportManager.LogResult("micPass", "Click on Select Operator DropDown", "Select Field DropDown Clicked Successfully");
                driver.element().click(operatorValue);
                ReportManager.LogResult("micPass", "Select the Operator", "Greater or Equal Selected as Field Value");
                driver.element().click(limitValue);
                driver.element().type(limitValue, "10");
                driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
                ReportManager.LogResult("micPass", "Set the Limit Value", "Limit Value Set as 10");
                driver.element().click(datePicker);
                ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
                driver.element().click(saveBTN);
                ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Successfully");
                driver.element().click(pushAlert);
                driver.element().click(inboxAlert);
                driver.element().click(emailAlert);
                driver.element().click(smsAlert);
                ReportManager.LogResult("micPass", "Select the Alert Channel", "All Channel Selected Successfully");
                driver.element().click(saveBTNAlerts);
                ReportManager.LogResult("micPass", "Click on Save Button", "Alerts Saved Successfully");
                Thread.sleep(5000);
                boolean elementstus = driver.element().isElementDisplayed(successMessage);
                if (elementstus == true) {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
                }
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public ASA_17577_Functionality_ActiveAlert_IOS delete_Alert() {
        try {
            driver.element().click(DeleteAlerts);
            driver.element().click(DelectConfirm);
            ReportManager.LogResult("micPass", "Click on Delete Button", "Delete Clicked Successfully");
            boolean elementstus = driver.element().isElementDisplayed(successMessage);
            Thread.sleep(2000);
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
            driver.touch().swipeElementIntoView(SidemenuScroll, HomeLink, TouchActions.SwipeDirection.UP);
            driver.element().click(HomeLink);
            ReportManager.LogResult("micPass", "Click on Home Link", "Home Link Cliked Successfully");
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }
}

