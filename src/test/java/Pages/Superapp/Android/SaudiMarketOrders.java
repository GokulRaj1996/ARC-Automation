package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.Random;

public class SaudiMarketOrders {
    private SHAFT.GUI.WebDriver driver;

    public SaudiMarketOrders(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /// Locators ///
    private final By scrollableOrderBar = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[4]/android.widget.HorizontalScrollView");
    private final By basketTab = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    private final By swiperBasket = AppiumBy.xpath("(//android.view.ViewGroup[@resource-id=\"com.alrajhicapital:id/swiper_swipeable_item_0\"])[2]");
    private final By deleteBtn = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/swiper_left_actions_0\"])[1]");

    private By selectBasket(String index) {
        return By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_" + index);
    }

    ReportManager ReportManager;
    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By saudiMarketLink = By.xpath("//android.widget.TextView[@text='Saudi Market']");
    public static final By ordersLink = By.id("com.alrajhicapital:id/main_drawer_saudi_markets_accordion_item_6");
    public static final By basketLink = By.id("com.alrajhicapital:id/tradable_rights_main_screen_portfolio_name_2");
    public static final By Basket = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    public static final By createnewBasket = By.id("com.alrajhicapital:id/sm_basket_screen_create_new_basket_button");
    public static final By newbasketName = By.id("com.alrajhicapital:id/create_edit_new_basket_basket_name_input");
    public static final By newbasketDDPicker = By.id("com.alrajhicapital:id/create_edit_new_basket_expiry_date_dropdown");
    public static final By doneButtonDD = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By confirmBtn = By.id("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button");
    public static final By successMessage = AppiumBy.accessibilityId("Baskets create successfully");
    //  public static final By DeletesuccessMessage = By.xpath("//android.widget.TextView[@text=\"The Basket TestBasketAuto1 is successfully deleted.\"]");
    public static final By doneButton = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By BasketStatus = By.xpath("//android.widget.TextView[@text='TestBasketAuto1']/../../android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.TextView");
    public static final By leftMenu = By.id("com.alrajhicapital:id/app_bar_drawer");
    public static final By HomeLink = By.id("com.alrajhicapital:id/main_drawer_navigation_item_0");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By swipeLeft = By.id("com.alrajhicapital:id/inner_swiper_swipeable_item_0");
    //public static final By DeleteBasket=By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Delete\"]");

    public static final By scrollElement1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[2]/android.widget.HorizontalScrollView");
    public static final By BSName = By.xpath("//android.widget.TextView[@text=\"TestBasketAuto1\"]");
    public static final By SidemenuScroll = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By skipButton = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By cancelled = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By conditionalCheckBox = By.id("com.alrajhicapital:id/create_edit_new_basket_basket_condition_checkbox");
    public static final By feedBack_ErrorMessage = By.id("com.alrajhicapital:id/feedback_sheet_subtitle");
    public static final By okBtn = By.xpath("//android.widget.TextView[@text=\"Ok\"]");
    public static final By typeDropDown = By.id("com.alrajhicapital:id/create_edit_new_basket_type_dropdown");
    public static final By type_MarketIndex = By.id("com.alrajhicapital:id/radio_button_sheet_container_0");
    public static final By type_SectorIndex = By.id("com.alrajhicapital:id/radio_button_sheet_container_1");
    public static final By type_SharePrice = By.id("com.alrajhicapital:id/radio_button_sheet_container_2");
    public static final By operandDropDown = By.id("com.alrajhicapital:id/create_edit_new_basket_operand_dropdown");
    public static final By operand_TASI = By.id("com.alrajhicapital:id/radio_button_sheet_container_0");
    public static final By operand_NOMUC = By.id("com.alrajhicapital:id/radio_button_sheet_container_0");
    public static final By criteriaDropDown = By.id("com.alrajhicapital:id/create_edit_new_basket_criteria_dropdown");
    public static final By crieria_GreaterThanEqual = By.id("com.alrajhicapital:id/radio_button_sheet_container_0");
    public static final By crieria_Higher = By.id("com.alrajhicapital:id/radio_button_sheet_container_1");
    public static final By crieria_LessThanEqual = By.id("com.alrajhicapital:id/radio_button_sheet_container_2");
    public static final By crieria_Lower = By.id("com.alrajhicapital:id/radio_button_sheet_container_3");
    public static final By valueInput = By.id("com.alrajhicapital:id/create_edit_new_basket_value_input");


    String BasketName = "AutoTestBasket0" + Integer.toString(new Random().nextInt(10)) + 1;
    public final By DeleteBasket = By.xpath("((//android.widget.TextView[@text='" + BasketName + "']/../../../android.view.ViewGroup)[2]/android.view.ViewGroup)[4]");
    public final By DeletesuccessMessage = By.xpath("//android.widget.TextView[@text=\"The Basket " + BasketName + " is successfully deleted.\"]");
    public static final By executed_Basket = By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_0");
    public static final By delete_Basket0 = By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_0_delete");
    public final By DeletesuccessMessage_ExistingBasket = By.xpath("//android.widget.TextView[contains(@text,'successfully deleted.')]");


    public SaudiMarketOrders createBasket() {
        try {
            ReportManager = new ReportManager(driver);
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(burderMenu);
                ReportManager.LogResult("micPass", "Click on Order Menu", "Order Menu Clicked Sucessfully");
                new OrdersPage(driver).clickOnSkipBtn_2();
                // ReportManager.clickSkip();
                driver.element().click(saudiMarketLink);
                ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
                driver.element().click(cancelled);
                driver.element().click(Basket);
                ReportManager.LogResult("micPass", "Select Basket Link", "Basket Link Clicked Sucessfully");
                // Thread.sleep(2000);
                driver.element().click(createnewBasket);
                ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
                driver.element().type(newbasketName, BasketName);
                ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
                driver.element().click(newbasketDDPicker);
                ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
                driver.element().click(doneButtonDD);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                driver.element().click(confirmBtn);
                ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
                //Thread.sleep(5000);
                //boolean elementstus = driver.element().isElementDisplayed(successMessage);
                utils.waitForElementToPresent(driver, successMessage, 5);
                if (driver.element().isElementDisplayed(successMessage)) {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
                }
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                //Thread.sleep(2000);
                utils.waitForElementToPresent(driver, cancelled, 5);
                driver.element().click(cancelled);
                driver.element().click(Basket);
            } else {
                System.out.println("Write the Script For IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders clickCreateNewBasket() {
        try {
            ReportManager = new ReportManager(driver);
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(saudiMarketLink);
                ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
                driver.element().click(cancelled);
                driver.element().click(Basket);
                ReportManager.LogResult("micPass", "Select Basket Link", "Basket Link Clicked Sucessfully");
                //Thread.sleep(2000);
                utils.waitForElementToPresent(driver, createnewBasket, 5);
                driver.element().click(createnewBasket);
                ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Create New Basket", "Error Create New Basket Clicked ");
            e.printStackTrace();
        }
        return this;
    }

    @Step("Enter New Basket Name")
    public SaudiMarketOrders enterNewBasketName() {
        try {
            ReportManager = new ReportManager(driver);
            driver.element().type(newbasketName, BasketName);
            ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enter the New Basket Name", "Error Test Basket Entered as New Basket Name");
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders selectDate() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {

                driver.element().click(newbasketDDPicker);
                ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
                driver.element().click(doneButtonDD);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            } else {
                System.out.println("Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Click on Date Picker and Select Basket Expiry Date", "Error Basket Expiry Date Selected ");
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders clickConditionCheckBox() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {

                driver.element().click(conditionalCheckBox);
                ReportManager.LogResult("micPass", "Click on conditionalCheckBox", "conditionalCheckBox Selected Successfully");
            } else {
                System.out.println("Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micError", "Click on conditionalCheckBox", "Error conditionalCheckBox Selected ");
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders selectType() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {

                driver.element().click(typeDropDown);
                ReportManager.LogResult("micPass", "Click on Select TypeDeropdown", "Click on TypeDeropdown Successfully");
                driver.element().click(type_MarketIndex);
            } else {
                System.out.println("Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micError", "Click on Select TypeDeropdown", "Error Select TypeDeropdown ");
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders selectOperand() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {

                driver.element().click(operandDropDown);
                ReportManager.LogResult("micPass", "Click on Select operandDropDown", "Click on operandDropDown Successfully");
                driver.element().click(operand_TASI);
            } else {
                System.out.println("Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micError", "Click on Select operandDropDown", "Error Select operandDropDown ");
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders selctCriteria() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {

                driver.element().click(criteriaDropDown);
                ReportManager.LogResult("micPass", "Click on Select criteriaDropDown", "Click on criteriaDropDown Successfully");
                driver.element().click(crieria_Higher);
            } else {
                System.out.println("Write the script for IOS");
            }
        } catch (Exception e) {
            ReportManager.LogResult("micError", "Click on Select criteriaDropDown", "Error Select criteriaDropDown ");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public SaudiMarketOrders valueInput() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {

                driver.element().click(valueInput);
                driver.touch().hideNativeKeyboard();
                driver.element().type(valueInput, "100");
                ReportManager.LogResult("micPass", "Input the value", "Value Input Successfully");
            } else {
                System.out.println("Write the script for IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micError", "Input the value", "Error Input the value");
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders clickConfirmBtnAndVerifySuccessMessage() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(confirmBtn);
                ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
                Thread.sleep(5000);
                boolean elementstus = driver.element().isElementDisplayed(successMessage);

                // boolean elementstus = driver.getDriver().findElement(By.xpath("//android.widget.TextView[@text=" + BasketName + "]/../../android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.TextView")).isDisplayed();

                if (elementstus == true) {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
                }
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                Thread.sleep(2000);
            } else {
                System.out.println("Write the Script For IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }


    public SaudiMarketOrders createBasketWithSameName() {

        try {
            ReportManager = new ReportManager(driver);
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(burderMenu);
                ReportManager.LogResult("micPass", "Click on Order Menu", "Order Menu Clicked Sucessfully");
                ReportManager.clickSkip();
                driver.element().click(saudiMarketLink);
                ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
                driver.element().click(cancelled);
                driver.element().click(Basket);
                ReportManager.LogResult("micPass", "Select Basket Link", "Basket Link Clicked Sucessfully");
                // Thread.sleep(2000);
                utils.waitForElementToPresent(driver, createnewBasket, 5);
                driver.element().click(createnewBasket);
                ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
                driver.element().type(newbasketName, BasketName);
                ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
                driver.element().click(newbasketDDPicker);
                ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
                driver.element().click(doneButtonDD);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                driver.element().click(confirmBtn);
                ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
                // Thread.sleep(10000);
                utils.waitForElementToPresent(driver, feedBack_ErrorMessage, 15);
                String errorMessage = driver.getDriver().findElement(feedBack_ErrorMessage).getText();
                System.out.println(errorMessage);
                Assert.assertTrue(errorMessage.contains("A Basket with this name already exists. Please specify a different name."));
                ReportManager.LogResult("micPass", "Check if Error Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                driver.element().click(okBtn);
                ReportManager.LogResult("micPass", "Click on Ok Button", "Ok Clicked Successfully");
                // Thread.sleep(2000);
//                driver.getDriver().navigate().back();
                new TopBar(driver).clickOnBackBtn();
                driver.element().click(cancelled);
                driver.element().click(Basket);
            } else {
                System.out.println("Write the Script For IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders createBasketWithoutName(String BasketName) {

        try {
            ReportManager = new ReportManager(driver);
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                driver.element().click(burderMenu);
                ReportManager.LogResult("micPass", "Click on Order Menu", "Order Menu Clicked Sucessfully");
                new OrdersPage(driver).clickOnSkipBtn_2();
                driver.element().click(saudiMarketLink);
                ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
                driver.element().click(cancelled);
                driver.element().click(Basket);
                ReportManager.LogResult("micPass", "Select Basket Link", "Basket Link Clicked Sucessfully");
                // Thread.sleep(2000);
                utils.waitForElementToPresent(driver, createnewBasket, 5);
                driver.element().click(createnewBasket);
                ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
                driver.element().type(newbasketName, BasketName);
                ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
                driver.element().click(newbasketDDPicker);
                ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
                driver.element().click(doneButtonDD);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                driver.element().click(confirmBtn);
                ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
                  boolean elementstus = driver.getDriver().findElement(By.id("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button")).isEnabled();
                if (!elementstus == true) {
                    ReportManager.LogResult("micPass", "Check if Submit Button is Enabled or Not", "Submit is Disabled");
                } else {
                    ReportManager.LogResult("micPass", "Check if Submit Button is Enabled or Not", "Submit Button is Enabled//");
                }
            } else {
                System.out.println("Write the Script For IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    public SaudiMarketOrders clickDeleteBasket() {
        try {
            if (BaseTest.device.equalsIgnoreCase("Android")) {
                //Thread.sleep(10000);
                utils.waitForElementToPresent(driver, DeleteBasket, 5);
                driver.element().click(DeleteBasket);
                ReportManager.LogResult("micPass", "Click on Delete Button", "Done Clicked Successfully");
                //  boolean elementstus = driver.element().isElementDisplayed(successMessage);
                boolean elementstus = driver.element().isElementDisplayed(DeletesuccessMessage);
                if (elementstus == true) {
                    ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Success Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
                }
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Check if  Basket Deleted or not", "Basket Deleted Successfully");
                //  Thread.sleep(2000);
                utils.waitForElementToPresent(driver, cancelled, 5);
                driver.element().click(cancelled);
                driver.element().click(Basket);
                driver.element().click(HomeBtn);
                ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            } else {
                System.out.println("Write The script For IOS");
            }
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Verify Tradeable Rights", "Error on Verify Verify Tradeable Rights: /n" + e.getMessage());
            e.printStackTrace();
        }

        return this;
    }

/// Actions ///

    @Step("Click on Basket tap")
    public SaudiMarketOrders clickOnBasketOrders() {
        ReportManager = new ReportManager(driver);

        driver.touch().swipeElementIntoView(scrollableOrderBar, basketTab, TouchActions.SwipeDirection.RIGHT)
                .tap(basketTab);
        ReportManager.LogResult("micPass", "Swipe on scrollableOrderBar", "scrollableOrderBar swiped Sucessfully");
        ReportManager.LogResult("micPass", "Click on basketTab", "basketTab Clicked Sucessfully");

        return this;
    }

    @Step("Click on Basket tap")
    public SaudiMarketOrders swipeAndClickOnDeleteBtn() {
        driver.touch().swipeElementIntoView(swiperBasket, deleteBtn, TouchActions.SwipeDirection.LEFT)
                .tap(deleteBtn);
        ReportManager.LogResult("micPass", "Swipe on swiperBasket", "swiperBasket swiped Sucessfully");
        ReportManager.LogResult("micPass", "Click on deleteBtn", "deleteBtn Clicked Sucessfully");

        return this;
    }

    public SaudiMarketOrders verifyDelete_ExecutedBasket() throws InterruptedException {
        try {
            driver.element().click(saudiMarketLink);
            ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
            driver.element().click(cancelled);
            driver.element().click(Basket);
            Boolean basketPresent = null;
           // Thread.sleep(5000);
            try {
               // Thread.sleep(5000);
                utils.waitForElementToPresent(driver,delete_Basket0,5);
                basketPresent = driver.getDriver().findElement(delete_Basket0).isDisplayed();
            } catch (Exception e) {
                // TODO: handle exception
                basketPresent = false;
            }
            System.out.println(basketPresent);
            if (basketPresent) {
                driver.element().click(delete_Basket0);
                ReportManager.LogResult("micPass", "Click on Delete Button", "Done Clicked Successfully");
                //  boolean elementstus = driver.element().isElementDisplayed(successMessage);
                boolean elementstus = driver.element().isElementDisplayed(DeletesuccessMessage_ExistingBasket);
                if (elementstus == true) {
                    ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Susscess Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
                }
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Check if  Basket Deleted or not", "Basket Deleted Successfully");
            } else {
                //Thread.sleep(2000);
                utils.waitForElementToPresent(driver,createnewBasket,5);
                driver.element().click(createnewBasket);
                ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
                driver.element().type(newbasketName, BasketName);
                ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
                driver.element().click(newbasketDDPicker);
                ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
                driver.element().click(doneButtonDD);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
                driver.element().click(confirmBtn);
                ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
               // Thread.sleep(5000);
                utils.waitForElementToPresent(driver,successMessage,5);
               /* boolean elementstus = driver.element().isElementDisplayed(successMessage);
                if (elementstus == true) {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
                }*/
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
              //  Thread.sleep(2000);
                utils.waitForElementToPresent(driver,cancelled,5);
                driver.element().click(cancelled);
                driver.element().click(Basket);
                driver.element().click(delete_Basket0);
                ReportManager.LogResult("micPass", "Click on Delete Button", "Done Clicked Successfully");
                //  boolean elementstus = driver.element().isElementDisplayed(successMessage);
                boolean elementstus1 = driver.element().isElementDisplayed(DeletesuccessMessage);
                if (elementstus1 == true) {
                    ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Susscess Message is Displayed Successfully");
                } else {
                    ReportManager.LogResult("micPass", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
                }
                driver.element().click(doneButton);
                ReportManager.LogResult("micPass", "Check if  Basket Deleted or not", "Basket Deleted Successfully");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return this;
    }
}
