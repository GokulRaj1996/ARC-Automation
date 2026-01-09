package Pages.Superapp.SanityPages;

import Helper.utils;
import org.openqa.selenium.By;

import com.shaft.driver.SHAFT;

import Report.ReportManager;
import Tests.BaseTest;

import java.util.Random;

public class ASA_11697_Verify_Basket_Fuctionality {
    public SHAFT.GUI.WebDriver driver;
    ReportManager ReportManager;

    public ASA_11697_Verify_Basket_Fuctionality(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By burderMenu = By.id("com.alrajhicapital:id/homepage_tab_3");
    public static final By saudiMarketLink = By.xpath("(//android.widget.TextView[@text='Saudi Market'])");
    public static final By ordersLink = By.id("com.alrajhicapital:id/main_drawer_saudi_markets_accordion_item_6");
    public static final By basketLink = By.id("com.alrajhicapital:id/tradable_rights_main_screen_portfolio_name_2");
    public static final By Basket = By.id("com.alrajhicapital:id/sm_orders_order_pill_5");
    public static final By createnewBasket = By.id("com.alrajhicapital:id/sm_basket_screen_create_new_basket_button");
    public static final By newbasketName = By.id("com.alrajhicapital:id/create_edit_new_basket_basket_name_input");
    public static final By newbasketDDPicker = By.id("com.alrajhicapital:id/create_edit_new_basket_expiry_date_dropdown");
    public static final By doneButtonDD = By.id("com.alrajhicapital:id/single_day_picker_sheet_save_button");
    public static final By confirmBtn = By.id("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button");
    public static final By successMessage = By.xpath("//android.widget.TextView[@text=\"The basket has been successfully created.\"]");
    public static final By DeletesuccessMessage = By.xpath("//android.widget.TextView[@text=\"The Basket TestBasketAuto1 is successfully deleted.\"]");
    public static final By doneButton = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By BasketStatus = By.xpath("//android.widget.TextView[@text='TestBasketAuto1']/../../android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.TextView");
    public static final By leftMenu = By.id("com.alrajhicapital:id/app_bar_drawer");
    public static final By HomeLink = By.id("com.alrajhicapital:id/main_drawer_navigation_item_0");
    public static final By backLink = By.xpath("//android.widget.TextView[@text='']");
    public static final By swipeLeft = By.id("com.alrajhicapital:id/inner_swiper_swipeable_item_0");
    //public static final By DeleteBasket=By.xpath("//android.widget.TextView[@content-desc=\"text_press\" and @text=\"Delete\"]");
    public static final By DeleteBasket = By.xpath("((//android.widget.TextView[@text='TestBasketAuto1']/../../../android.view.ViewGroup)[2]/android.view.ViewGroup)[4]");
    public static final By deleteIcon = By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_0_delete");
    public static final By Ok = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    public static final By scrollElement1 = By.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/view_item\"])[2]/android.widget.HorizontalScrollView");
    public static final By BSName = By.xpath("//android.widget.TextView[@text=\"TestBasketAuto1\"]");
    public static final By SidemenuScroll = By.id("com.alrajhicapital:id/main_drawer_drawer_container");
    public static final By skipButton = By.xpath("//android.widget.TextView[@text='Skip']");
    public static final By HomeBtn = By.id("com.alrajhicapital:id/homepage_tab_0");
    public static final By cancelled = By.id("com.alrajhicapital:id/sm_orders_order_pill_3");
    public static final By editbtn = By.id("com.alrajhicapital:id/sm_basket_screen_basket_item_0_pen");
    public static final By editClick = By.id("com.alrajhicapital:id/create_edit_new_basket_confirm_edit_button");

    public void VerifyBasketFuctionality() {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on Order Menu", "Order Menu Clicked Sucessfully");
            ReportManager.clickSkip();
            driver.element().click(saudiMarketLink);
            ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
            driver.element().click(cancelled);
            driver.element().click(Basket);
            ReportManager.LogResult("micPass", "Select Basket Link", "Basket Link Clicked Sucessfully");
            //Thread.sleep(2000);
            utils.waitForElementToPresent(driver, createnewBasket, 4);
            driver.element().click(createnewBasket);
            ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
            Random random = new Random();
            int randomNumber = random.nextInt(900) + 100;
            String basketname = String.valueOf(randomNumber);
            driver.element().type(newbasketName, "Basket" + basketname);
            ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
            driver.element().click(newbasketDDPicker);
            ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
            driver.element().click(doneButtonDD);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            driver.element().click(confirmBtn);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver, successMessage, 4);
            boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            // Thread.sleep(2000);
            utils.waitForElementToPresent(driver, cancelled, 4);
            driver.element().click(cancelled);
            driver.element().click(Basket);
            String basketStatus = driver.element().getText(BasketStatus);
            ReportManager.LogResult("micPass", "Verify the Basket Status", "Basket Status is " + basketStatus);
            driver.element().click(DeleteBasket);
            ReportManager.LogResult("micPass", "Click on Delete Button", "Done Clicked Successfully");
            elementstus = driver.element().isElementDisplayed(DeletesuccessMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Delete Basket Susscess Message is Displayed or Not", " Delete Basket Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if  Delete Basket Susscess Message is Displayed or Not", "Error on  Delete Basket");
            }
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Check if  Basket Deleted or not", "Basket Deleted Successfully");
            driver.element().click(HomeBtn);
            ReportManager.LogResult("micPass", "Verify Home Page", "HomePage Loaded Successfully");
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Verify Tradeable Rights", "Error on Verify Verify Tradeable Rights: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

    public void edit_Basket() {
        try {
            driver.element().click(editbtn);
            driver.element().clear(newbasketName);
            Random random = new Random();
            int randomNumber = random.nextInt(900) + 100;
            String editedbasketname = String.valueOf(randomNumber);
            driver.element().type(newbasketName, "Basket" + editedbasketname);
            driver.element().click(editClick);
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            driver.element().click(deleteIcon);
            driver.element().click(Ok);
            ReportManager.LogResult("micPass", "Click on Delete Button", "Done Clicked Successfully");
        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Verify EditBasket", "Error on EditBasket: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

    public void createBasket() throws InterruptedException {

        try {
            ReportManager = new ReportManager(driver);
            driver.element().click(burderMenu);
            ReportManager.LogResult("micPass", "Click on Order Menu", "Order Menu Clicked Sucessfully");
            ReportManager.clickSkip();
            driver.element().click(saudiMarketLink);
            ReportManager.LogResult("micPass", "Click on Saudi Market Link", "Saudi Market Link Clicked Sucessfully");
//			String eleSelector ="new UiSelector().text(\"Orders\")";
//			ImmutableMap<String, String> imap = ImmutableMap.<String, String>builder()
//                    .put("strategy", "-android uiautomator")
//                    .put("selector", eleSelector)
//                    .put("direction", "up")
//                    .build();
//			driver.element().executeNativeMobileCommand("mobile: scroll", imap);
//			driver.element().click(ordersLink);
//			ReportManager.LogResult("micPass","Click on Orders","Orders Clicked Sucessfully");
//			Thread.sleep(2000);
            //driver.touch().swipeElementIntoView("Basket", SwipeDirection.RIGHT).performTouchAction();

            //driver.touch().swipeElementIntoView(scrollElement1, Basket, SwipeDirection.RIGHT);
            driver.element().click(cancelled);
            driver.element().click(Basket);
            ReportManager.LogResult("micPass", "Select Basket Link", "Basket Link Clicked Sucessfully");
           // Thread.sleep(2000);
            utils.waitForElementToPresent(driver,createnewBasket,4);
            driver.element().click(createnewBasket);
            ReportManager.LogResult("micPass", "Click on Create New Basket", "Create New Basket Clicked Sucessfully");
            Random random = new Random();
            int randomNumber = random.nextInt(900) + 100;
            String basketname = String.valueOf(randomNumber);
            driver.element().type(newbasketName, "Basket" + basketname);
            ReportManager.LogResult("micPass", "Enter the New Basket Name", "Test Basket Entered as New Basket Name");
            driver.element().click(newbasketDDPicker);
            ReportManager.LogResult("micPass", "Click on Date Picker and Select Basket Expiry Date", "Basket Expiry Date Selected Successfully");
            driver.element().click(doneButtonDD);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");
            driver.element().click(confirmBtn);
            ReportManager.LogResult("micPass", "Click on Confirm Button", "Confirm Button Clicked Successfully");
            //Thread.sleep(5000);
            utils.waitForElementToPresent(driver,successMessage,4);
            boolean elementstus = driver.element().isElementDisplayed(successMessage);
            if (elementstus == true) {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Susscess Message is Displayed Successfully");
            } else {
                ReportManager.LogResult("micPass", "Check if Susscess Message is Displayed or Not", "Error on Rename the Portfolio");
            }
            driver.element().click(doneButton);
            ReportManager.LogResult("micPass", "Click on Done Button", "Done Clicked Successfully");

        } catch (Exception e) {

            ReportManager.LogResult("micFail", "Verify CreateBasket", "Error on CreateBasket: /n" + e.getMessage());
            e.printStackTrace();
        }

    }

}
