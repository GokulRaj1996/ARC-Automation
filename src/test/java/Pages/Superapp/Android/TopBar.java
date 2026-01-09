package Pages.Superapp.Android;

import Helper.utils;
import Pages.Superapp.IOS.Profile_SettingsPage;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.Duration;

public class TopBar {
    private SHAFT.GUI.WebDriver driver;

    public TopBar(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By backBtn = By.id("com.alrajhicapital:id/app_bar_back_button");
    private final By backTradeBtn = By.id("com.alrajhicapital:id/trade_pad_header_back_icon");
    private final By threeDotsBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By loyaltyIcon = By.id("com.alrajhicapital:id/sm_dashboard_loyalty_icon");
    private final By appBarContainter = By.id("com.alrajhicapital:id/app_bar_container");
    private final By searchBtn = By.id("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By gotItBtn = By.id("com.alrajhicapital:id/Got_it");
    private final By profileIcon = By.id("com.alrajhicapital:id/avatar_press");
    private final By notificationIcon = By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By products_DM = By.id("com.alrajhicapital:id/selectedProduct");
    private final By trader_btn = By.id("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By dropDown_DDl = By.id("com.alrajhicapital:id/select_product_press");

    private By productsOptions_TradersMode(String index) {
        return By.id("com.alrajhicapital:id/product_item_" + index);
    }

    private By productsOptions_DDL(String index) {
        return By.id("com.alrajhicapital:id/selected_product_" + index);
    }
    //////////// Actions //////////////


    @Step("Click on trade btn")
    public TopBar clickOnTradeBtn() throws InterruptedException {
        driver.element().verifyThat(trader_btn).exists().perform();
        utils.tapByLocation(driver, trader_btn);
        ReportManager.LogResult("micPass", "Click on trade btn", "clicked Successfully");
        return this;
    }

    @Step("check and enable trader mode")
    public TopBar checkAndEnableLiteMode() throws InterruptedException {
        if (!driver.element().get().domAttribute(trader_btn, "content-desc").equalsIgnoreCase("Trade, Button")) {
            new SettingsPage(driver).clickOnProfileBtn()
                    .clickOnLiteModeToggle();
            //ReportManager.clickSkip();
        }
        ReportManager.LogResult("micPass", "check and enable trader mode", "enabled Successfully");
        return this;
    }

    @Step("check and disable trader mode")
    public TopBar checkAndDisableLiteMode() throws InterruptedException {
        try {
            if (driver.element().get().domAttribute(trader_btn, "content-desc").equalsIgnoreCase("Trade, Button")) {
                new SettingsPage(driver).clickOnProfileBtn()
                        .clickOnLiteModeToggle();
                ReportManager.clickSkip();
                ReportManager.LogResult("micPass", "check and disable trader mode", "enabled Successfully");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("Click on notification icon")
    public TopBar clickOnNotificationBtn() {
        driver.touch().tap(notificationIcon);
        ReportManager.LogResult("micPass", "Click on notification icon", "notification icon clicked Successfully");
        return this;
    }

    @Step("Click on Profile Icon")
    public TopBar clickOnProfileIcon() throws InterruptedException {
        Thread.sleep(7000);
        if (BaseTest.device.equalsIgnoreCase("android")) {
            driver.touch().tap(profileIcon);
        } else {
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(52, 86))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                    .perform();
        }
        ReportManager.LogResult("micPass", "Click on profile icon", "profile icon clicked Successfully");
        return this;
    }

    @Step("Click on Profile Icon")
    public TopBar clickOnProfileIconIOS() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(54, 85))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .perform();
        ReportManager.LogResult("micPass", "Click on profile icon", "profile icon clicked Successfully");
        return this;
    }

    @Step("Click on search button")
    public TopBar clickOnNotificationIcon() {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(notificationIcon);
        } else {
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(392, 85))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                    .perform();
        }
        BaseTest.executionStatus = "Success";
        ReportManager.LogResult("micPass", "Click on notification button", "notification button clicked Successfully");
        return this;
    }

    @Step("Click on search button")
    public TopBar clickOnSearchBtnIOS() {
        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .tap(PointOption.point(349, 83))
                .perform();
        driver.touch().tap(gotItBtn);

        ReportManager.LogResult("micPass", "Click on search button", "search button clicked Successfully");
        BaseTest.executionStatus = "Success";


        return this;
    }

    @Step("Click on search button")
    public TopBar clickOnSearchBtn() throws InterruptedException {
        Thread.sleep(4000);
        driver.touch().tap(searchBtn);//.tap(gotItBtn);
        ReportManager.clickGotit();
        ReportManager.LogResult("micPass", "Click on search button", "search button clicked Successfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("verify on back button")
    public TopBar verifyOnAppBar() {
        driver.verifyThat().element(appBarContainter).exists().perform();
        ReportManager.LogResult("micPass", "verify existing of top bar", "top bar verified Successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on trade back button")
    public TopBar clickOnBackTradeBtn() {
        driver.element().verifyThat(backBtn).exists().perform();
        driver.touch().tap(backBtn);
        ReportManager.LogResult("micPass", "Click on backBtn", "backBtn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on back button")
    public TopBar clickOnBackBtn() {
        driver.touch().tap(backBtn);
        ReportManager.LogResult("micPass", "Click on backBtn", "backBtn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on back button")
    public TopBar clickOnBackNative() throws InterruptedException {
        utils.tapOnElement(driver,backBtn,2);
        ReportManager.LogResult("micPass", "Click on backBtn", "backBtn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click on 3 dots button")
    public TopBar clickOn3DotsBtn() {
        driver.touch().tap(threeDotsBtn);

        ReportManager.LogResult("micPass", "Click on threeDotsBtn", "threeDotsBtn Clicked Sucessfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Click on loyalty points icon")
    public TopBar clickOnLoyaltyPointsIcon() {
        driver.touch().tap(loyaltyIcon);
        ReportManager.LogResult("micPass", "Click on loyaltyIcon", "loyaltyIcon Clicked Sucessfully");
        BaseTest.executionStatus = "Success";

        return this;
    }

    @Step("Check product is selected and select it if not")
    public TopBar checkDDLDefaultValue() throws InterruptedException {

        Boolean eleStatus = null;
       Boolean eleStatus_TradersMode=null;
        try {
            eleStatus = driver.getDriver().findElement(dropDown_DDl).isDisplayed();

        } catch (Exception e) {
            eleStatus = false;
        }
        try {
            eleStatus_TradersMode = driver.getDriver().findElement(products_DM).isDisplayed();

        } catch (Exception e) {
            eleStatus_TradersMode = false;
        }
           if(eleStatus) {
               System.out.println("Entered into  SuperApp Normal Mode & Verify default value is ALL Products");
               if (!utils.getElementAttribute(driver, dropDown_DDl, "text", 10).equalsIgnoreCase("All Products")) {
                   selectProductOption("All Products");
                   ReportManager.LogResult("micPass", "Check DDL Default value as All Product", "Selected Successfully");

               }
           }
               if(eleStatus_TradersMode)
               {
                   System.out.println("Entered into TradersMode & Verify default value is Saudi Market");
                   if (!utils.getElementAttribute(driver, products_DM, "text", 10).equalsIgnoreCase("Saudi Market")) {
                       selectProductTraderOption("Saudi Market");
                       ReportManager.LogResult("micPass", "Check DDL Default value as Saudi Market", "Selected Successfully");

                   }
           }
        return this;
    }

    @Step("Select All Products option from the products DM")
    public TopBar selectProductOption(String productName) {
        clickOnProductsDM();
        switch (productName.toLowerCase()) {
            case "all products":
                driver.element().click(productsOptions_DDL("0"));
                break;
            case "saudimarket":
                driver.element().click(productsOptions_DDL("1"));
                break;
            case "investmentfund":
                driver.element().click(productsOptions_DDL("2"));
                break;
            case "international":
                driver.element().click(productsOptions_DDL("3"));
                break;
            case "crowdfund":
                driver.element().click(productsOptions_DDL("4"));
                break;
            case "alrajhimashorah":
                driver.element().click(productsOptions_DDL("5"));
                break;
            default:
                System.out.println("Invalid option: " + productName);
        }
        Report.ReportManager.LogResult("micPass", "Select All Products option from the products DM", "selected Successfully");
        return this;
    }


    @Step("Click on products DM TradersMode")
    public TopBar clickOnProductsDM_TradersMode() {
        utils.waitForElementToPresent(driver, products_DM, 40);
        driver.element().verifyThat(products_DM).exists().perform();
        driver.element().click(products_DM);
        Report.ReportManager.LogResult("micPass", "Click on products DM", "Clicked Successfully");
        return this;
    }

    @Step("Click on products DM ")
    public TopBar clickOnProductsDM() {
        utils.waitForElementToPresent(driver, dropDown_DDl, 40);
        driver.element().verifyThat(dropDown_DDl).exists().perform();
        driver.element().click(dropDown_DDl);
        Report.ReportManager.LogResult("micPass", "Click on products DM", "Clicked Successfully");
        return this;
    }

    @Step("Select All Products option from the products DM")
    public TopBar selectProductTraderOption(String productName) {
        clickOnProductsDM_TradersMode();
        switch (productName.toLowerCase()) {
            case "saudi market":
                driver.element().click(productsOptions_TradersMode("0"));
                break;
            case "investment fund":
                driver.element().click(productsOptions_TradersMode("1"));
                break;
            case "international":
                driver.element().click(productsOptions_TradersMode("2"));
                break;
            case "crowd fund":
                driver.element().click(productsOptions_TradersMode("3"));
                break;
            case "al rajhi mashorah":
                driver.element().click(productsOptions_TradersMode("4"));
                break;
            default:
                System.out.println("Invalid option: " + productName);
        }
        Report.ReportManager.LogResult("micPass", "Select " + productName + " option from the products DM", "selected Successfully");
        return this;
    }

    public TopBar checkAndSelectAllProducts() throws InterruptedException {
        Boolean eleStatus = null;
        try {
            eleStatus = driver.getDriver().findElement(dropDown_DDl).isDisplayed();

        } catch (Exception e) {
            eleStatus = false;
        }
        if (eleStatus) {
            selectProductOption("all products");
            ReportManager.LogResult("micPass", "Check product is selected and select it if not", "clicked Successfully");

        }

        return this;
    }


}


