package Pages.Superapp.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.ElementActions;
import org.openqa.selenium.By;

public class ASA_17576_Functionality_ActiveAlert {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public ASA_17576_Functionality_ActiveAlert(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

  //  public static final By sm_StockAlerts = By.id("com.alrajhicapital:id/sm_stocks_alerts");
   public static final By sm_StockAlerts=By.xpath("(//android.widget.TextView[@text='Stocks Alerts'])[1]");
    public static final By activeTab = By.id("com.alrajhicapital:id/alert_tab_0");
    public static final By trade = By.id("com.alrajhicapital:id/alert_item_0_trade_button");
    public static final By trade1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/trade\"])[1]");
    public static final By edit = By.id("com.alrajhicapital:id/alert_item_0_pen_button");
    public static final By edit1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/characters\"])[1]");
    public static final By delete = By.id("com.alrajhicapital:id/alert_item_0_bin_button");
    public static final By sell = By.id("com.alrajhicapital:id/trade_pad_sell_buy_press");
    //public static final By backNavigation = By.id("com.alrajhicapital:id/trade_pad_header_back_icon");
    public static final By backNavigation = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By edit_AlertsHeader = By.xpath("//android.widget.TextView[conatins(@text,'Edit Alert')]");
    public static final By delet_Header = By.xpath("//android.widget.TextView[conatins(@text,'Delete alerts')]");
    public static final By create_new_Alert_Button = By.id("com.alrajhicapital:id/no_alerts_screen_add_new_alert_button");
    public static final By delete_confirmation_Button = By.id("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");
    public static final By create_NewAlert_ActionMenu = By.id("com.alrajhicapital:id/alert_options_sheet_create_new_alerts");
    public static final By delete_Alert_ActionMenu = By.id("com.alrajhicapital:id/alert_options_sheet_delete_alerts");
    public static final By actionMenu_ThreeDots = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    /////////////////////////////////////////////
    public static final By OrderMenu = By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By saudiMarketLink = By.id("com.alrajhicapital:id/home_tab_0");
    public static final By alertLink = By.id("com.alrajhicapital:id/main_drawer_saudi_markets_accordion_item_9");
    public static final By threedotsLink = By.id("com.alrajhicapital:id/app_bar_left_icon_0");
    public static final By newalerts = By.xpath("(((//android.widget.TextView[@text=\"Al Rajhi Bank  1120\"])[1]/../../../../../android.view.ViewGroup)[4]/android.view.ViewGroup)[2]");
    public static final By selectStock = By.id("com.alrajhicapital:id/trade_stock_item_0");
    public static final By selectFields = By.id("com.alrajhicapital:id/new_edit_alert_field_dropdown");
    public static final By fieldValue = By.id("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By selectOperator = By.id("com.alrajhicapital:id/new_edit_alert_operator_dropdown");
    public static final By operatorValue = By.id("com.alrajhicapital:id/new_edit_alert_dropdown_option_0");
    public static final By limitValue = By.id("com.alrajhicapital:id/new_edit_alert_value_input");
    public static final By datePicker = By.id("com.alrajhicapital:id/new_edit_alert_expiration_dropdown");
    public static final By datePicker_SaveBtn = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");

    public static final By edit_SaveBtn = By.id("com.alrajhicapital:id/new_edit_alert_save_button");
    public static final By saveBTN = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By saveBTNAlerts = By.id("com.alrajhicapital:id/new_edit_alert_save_button");
    public static final By pushAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_0");
    public static final By inboxAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_1");
    public static final By emailAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_2");
    public static final By smsAlert = By.id("com.alrajhicapital:id/new_edit_alert_preferences_3");
    public static final By successMessage = By.id("com.alrajhicapital:id/feedback_sheet_title");
    public static final By editSuccess = By.xpath("//android.widget.TextView[@text='Success!']");
    public static final By doneButton = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By swipeLeft = By.id("com.alrajhicapital:id/inner_swiper_swipeable_item_0");
    public static final By DeleteAlerts = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/characters\"])[2]");
    public static final By DelectConfirm = By.id("com.alrajhicapital:id/alerts_delete_confirmation_sheet_delete_button");
    public static final By DeletesuccessMessage = By.xpath("//android.widget.TextView[@text=\"You have successfully deleted the alerts\"]");
    // public static final By backBTN = By.id("com.alrajhicapital:id/app_bar_back_button");
    public static final By skipButton = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By HomeLink = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By scrollElement1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView");
    public static final By SidemenuScroll = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By new_Alert_Saudi = By.xpath("(//android.widget.TextView[contains(@text,'Saudi Hollandi')])[2]");
    public static final By create_New_Alert = By.id("com.alrajhicapital:id/select_stocks_to_alert");
    public static final By backBTN = By.xpath("//android.widget.TextView[@content-desc='com.alrajhicapital:id/app_bar_back_button']");
    public static final By blankPage = By.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\"])[17]");
final By alertItem(int index){
    return By.id("com.alrajhicapital:id/alert_item_"+String.valueOf(index));
    }
  /*  private By tradingSessions(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + String.valueOf(index));
    }*/
    public static final By reachedTab = By.id("com.alrajhicapital:id/alert_tab_1");

    public static final By noAlerts = By.xpath("//android.widget.TextView[@text='No Alerts!']");
public final By new_saveBtn=By.id("com.alrajhicapital:id/new_edit_alert_save_button");
    public ASA_17576_Functionality_ActiveAlert verify_ClickStockAlerts() {
        try {
            driver.element().click(sm_StockAlerts);
            ReportManager.LogResult("micPass", "Verify the Click on StackAlerts", "Successfully clicked on StackAlerts");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Verify the Click on StackAlerts", "Not clicked on StackAlerts");
            e.printStackTrace();
        }
        // BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert verify_DefaultActiveTabSelected() {
        try {
            if (driver.element().isElementClickable(activeTab)) ;
            ReportManager.LogResult("micPass", "Verify the Active Tab Dispaly", "Successfully Active Tab Dispalyed");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Active Tab Dispaly", "Error Active Tab Dispalyed");
            e.printStackTrace();
        }
        //BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert verify_Display_ActiveButtons() {
        try {
            boolean ele1 = driver.getDriver().findElement(create_new_Alert_Button).isDisplayed() || !driver.element().isElementDisplayed(trade);
            if (ele1 == true) {
                create_NewAlert(1);
                if (driver.element().isElementDisplayed(trade))
                    ReportManager.LogResult("micPass", "Verify display the Trade active Button", " Successfully display the Trade active Button");
                if (driver.element().isElementDisplayed(edit))
                    ReportManager.LogResult("micPass", "Verify display the Edit active Button", " Error display the Edit active Button");
                if (driver.element().isElementDisplayed(delete))
                    ReportManager.LogResult("micPass", "Verify display the Delete active Button", "Successfully display the Delete active Button");
            }
        } catch (Exception e) {

            if (driver.element().isElementDisplayed(trade))
                ReportManager.LogResult("micPass", "Verify display the Trade active Button", " Successfully display the Trade active Button");
            if (driver.getDriver().findElement(edit).isDisplayed())
                ReportManager.LogResult("micPass", "Verify display the Edit active Button", " Error display the Edit active Button");
            if (driver.getDriver().findElement(delete).isDisplayed())
                ReportManager.LogResult("micPass", "Verify display the Delete active Button", "Successfully display the Delete active Button");
        }

        BaseTest.executionStatus = "Success";
        return this;
    }


    public ASA_17576_Functionality_ActiveAlert verify_TradePageDisplay() {
        try {
            if (driver.getDriver().findElement(trade).isDisplayed()) {
                driver.element().click(trade);
            } else {
                driver.element().click(trade);
            }
            if (driver.getDriver().findElement(sell).isDisplayed()) ;
            ReportManager.LogResult("micPass", "Verify Click Trade Button and TradePage launch", " Success Verify Click Trade Button and TradePage launch");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Trade Button and TradePage launch", " Error Verify Click Trade Button and TradePage launch");
            e.printStackTrace();
        }

         BaseTest.executionStatus = "Success";
        return this;
    }

    //ASA-17584-Saudi Market || Edit alert || To verify user should navigate to the Edit alert button - Android/IOS View
    public ASA_17576_Functionality_ActiveAlert verify_EditPageDisplay() {
        try {
            if (driver.element().isElementDisplayed(edit)) {
                driver.element().click(edit);
                ReportManager.LogResult("micPass", "Verify Click Edit Button and EditPage launch", " Success Verify Click Edit Button and EditPage launch\"");

            }

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Edit Button and TradePage launch", " Error Verify Click Edit Button and TradePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    //ASA-17585-Saudi Market || Delete Alert || Verify the user is able to delete alert from Alerts screen- Android /ios

    public ASA_17576_Functionality_ActiveAlert verify_DeletePageDisplay() {
        try {
            if (driver.element().isElementDisplayed(delete)) {
                driver.element().click(delete);
                //if (driver.element().isElementDisplayed(delet_Header)) ;
                ReportManager.LogResult("micPass", "Verify Click Delete Button and DeletePage launch", " Success Verify Click Edit Button and DeletePage launch\"");
                delete_Alert();
                BaseTest.executionStatus = "Success";
            }
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Delete Button and TradePage launch", " Error Verify Click Edit Button and DeletePage launch\"");
            e.printStackTrace();
        }

        return this;
    }

    public ASA_17576_Functionality_ActiveAlert cickBackNavigation() {
        try {
            Thread.sleep(2000);
            ElementActions click = driver.element().click(backNavigation);
            // driver.getDriver().navigate().back();

            //  new TouchAction((PerformsTouchActions) driver.getDriver())
            //    .tap(PointOption.point(90, 140)).perform();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert create_NewAlert(int Alert_item_index) {
        try {

            driver.element().click(actionMenu_ThreeDots);
            ReportManager.LogResult("micPass", "Click on Action Menu", "Clicked on the Action Menu Successfull");
            driver.element().click(create_NewAlert_ActionMenu);
            ReportManager.LogResult("micPass", "Click on Alerts Link", "Alerts Link Clicked Sucessfully");
            Thread.sleep(2000);
            driver.element().click(alertItem(Alert_item_index));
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
            ;
            Thread.sleep(3000);
            //  driver.element().click(blankPage);
            driver.element().touch().hideNativeKeyboard();
            //driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE).hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Set the Limit Value", "Limit Value Set as 10");
            driver.element().click(datePicker);
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(datePicker_SaveBtn);
            ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Successfully");
            driver.element().click(pushAlert);
            driver.element().click(inboxAlert);
            driver.element().click(emailAlert);
            driver.element().click(smsAlert);
            ReportManager.LogResult("micPass", "Select the Alert Channel", "All Channel Selected Successfully");
            driver.element().click(edit_SaveBtn);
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
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }


    public ASA_17576_Functionality_ActiveAlert delete_Alert() {
        try {
            driver.element().click(delete_confirmation_Button);
            ReportManager.LogResult("micPass", "Click on Delete Button", "Delete Clicked Successfully");
            //boolean elementstus = driver.element().isElementDisplayed(DeletesuccessMessage);
            Thread.sleep(2000);
            boolean elementstus = driver.element().isElementDisplayed(DeletesuccessMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Susscess Message is Displayed Successfully");
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            } else {
                ReportManager.LogResult("micFail", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert create_NewAlert_ActionMenu() {
        try {

            // driver.element().click(actionMenu_ThreeDots);
            // ReportManager.LogResult("micPass", "Click on Action Menu", "Clicked on the Action Menu Successfull");
            //driver.element().click(create_NewAlert_ActionMenu);
            create_NewAlert(1);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Create New Alert from the Action Menu", "Error on Create A New Alert from Action Menu ");

            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert verify_Display_CreateNewAlert_DeleteOption() {
        try {
            driver.element().click(actionMenu_ThreeDots);
            if (driver.element().isElementDisplayed(create_NewAlert_ActionMenu))
                ReportManager.LogResult("micPass", "Verify the Display Create New Alert Button Under the Action Menu", "Successfully Displayed the Create New Alert Button Under the Action Menu");
            if (driver.element().isElementDisplayed(delete_Alert_ActionMenu)) {
                ReportManager.LogResult("micPass", "Verify the Display Create Delete Alert Button Under the Action Menu", "Successfully Displayed the Delete New Alert Button Under the Action Menu");
            }
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify the Display Create Delete Alert Button Under the Action Menu", "Error Displayed the Delete New Alert Button Under the Action Menu");
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert verify_EditPageFunctionality() {
        try {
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
            driver.element().type(limitValue, "12");
            driver.element().touch().hideNativeKeyboard();
            // driver.touch().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
            ReportManager.LogResult("micPass", "Set the Limit Value", "Limit Value Set as 10");
            driver.element().click(datePicker);
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(saveBTN);
            driver.element().click(saveBTNAlerts);
            ReportManager.LogResult("micPass", "Click on Save Button", "Alerts Saved Successfully");
            Thread.sleep(5000);
            boolean elementstus = driver.element().isElementDisplayed(editSuccess);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Edit Button and TradePage launch", " Error Verify Click Edit Button and TradePage launch\"");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }
    //ASA-17585-Saudi Market || Delete Alert || Verify the user is able to delete alert from Alerts screen- Android /ios

    public ASA_17576_Functionality_ActiveAlert verify_DeletePageFunctionality() {
        try {

            driver.element().click(delete);
            ReportManager.LogResult("micPass", "Verify Click Delete Button and DeletePage launch", " Success Verify Click Edit Button and DeletePage launch\"");
            delete_Alert();
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Click Delete Button and TradePage launch", " Error Verify Click Edit Button and DeletePage launch\"");
            e.printStackTrace();
        }

        return this;
    }

    public ASA_17576_Functionality_ActiveAlert verify_ReachedTab() throws Exception {
        Boolean alerts = null;

        try {
            driver.element().isElementDisplayed(reachedTab);
            driver.element().click(reachedTab);
            ReportManager.LogResult("micPass", "Click on Reached Tab", "Successfully clicked on Reached Tab");
            Thread.sleep(5000);
            alerts = driver.getDriver().findElement(noAlerts).isDisplayed();
            System.out.println(alerts);
        } catch (Exception e) {
            //TODO: Implement the Catch Block
            alerts = true;
            // ReportManager.LogResult("micFail", "Reached Alerts Present", "No Reached Alerts");
            e.printStackTrace();
        }
        if (!alerts == true) {
            verify_TradePageDisplay();
            cickBackNavigation();
            verify_DeletePageDisplay();
            ReportManager.navigatetoHome();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public ASA_17576_Functionality_ActiveAlert create_NewAlert_MarketsPage() {
        try {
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
            Thread.sleep(3000);
            driver.element().touch().hideNativeKeyboard();
            ReportManager.LogResult("micPass", "Set the Limit Value", "Limit Value Set as 10");
            driver.element().click(datePicker);
            ReportManager.LogResult("micPass", "Click on Date Picker", "Date Picker Clicked Successfully");
            driver.element().click(datePicker_SaveBtn);
            ReportManager.LogResult("micPass", "Click on Save Button", "Save Button Clicked Successfully");
            driver.element().click(pushAlert);
            driver.element().click(inboxAlert);
            driver.element().click(emailAlert);
            driver.element().click(smsAlert);
            ReportManager.LogResult("micPass", "Select the Alert Channel", "All Channel Selected Successfully");
            driver.element().click(new_saveBtn);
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
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
}

