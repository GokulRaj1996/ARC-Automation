package Pages.Superapp.IOS;

import Helper.utils;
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
    private final By backBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_back_button");
    private final By backTradeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/trade_pad_header_back_icon");
    private final By threeDotsBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/button_3");
    private final By loyaltyIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/sm_dashboard_loyalty_icon");
    private final By appBarContainter = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_container");
    private final By searchBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By gotItBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/Got_it");
    //    private final By profileIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press_pressable");
    private final By profileIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/avatar_press");
    private final By notificationIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By downloadBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By closeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By voiceBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_2");
    private final By products_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/select_product_press");
    private final By productsTrader_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/selectedProduct");
    private final By productsTraderDM_txt = AppiumBy.accessibilityId("com.alrajhicapital:id/product_name");
    private final By trader_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By topBar_title = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By closeNativeSheet_btn = AppiumBy.accessibilityId("Close");
    private final By portfoliosTab = AppiumBy.accessibilityId("com.alrajhicapital:id/homepage_tab_2");
    private By productsOptions(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/selected_product_" + index);
    }

    private By productsoptionTrader(String index,String label) {
        return AppiumBy.xpath("//XCUIElementTypeOther[@name='com.alrajhicapital:id/product_item_"+index+"' and @label='" + label+"']");
    }

    //////////// Actions //////////////

    @Step("Click on trade btn")
    public TopBar clickOnTradeBtn() throws InterruptedException {
        driver.element().verifyThat(trader_btn).exists().perform();
        utils.tapByLocation(driver,trader_btn);
        ReportManager.LogResult("micPass", "Click on trade btn", "clicked Successfully");
        return this;
    }

    @Step("Click on portfolios")
    public TopBar clickOnPorfolios() {
        driver.touch().tap(portfoliosTab);
        ReportManager.LogResult("micPass", "tap on portfolio Btn", "portfolio Btn Clicked Successfully");
        return this;
    }
    @Step("check and enable trader mode")
    public TopBar checkAndEnableLiteMode() throws InterruptedException {
        if(!driver.element().get().domAttribute(trader_btn,"label").equalsIgnoreCase("Trade")){
            clickOnProfileIcon();
            new Profile_SettingsPage(driver).enableLiteMode();
            ReportManager.clickSkip();
        }
        ReportManager.LogResult("micPass", "check and enable trader mode", "enabled Successfully");
        return this;
    }
    @Step("check and disable trader mode")
    public TopBar checkAndDisableLiteMode() throws InterruptedException {
        if(driver.element().get().domAttribute(trader_btn,"label").equalsIgnoreCase("Trade")){
            clickOnProfileIcon();
            new Profile_SettingsPage(driver).disableLiteMode();
            ReportManager.clickSkip();
        }
        ReportManager.LogResult("micPass", "check and disable trader mode", "disable Successfully");
        return this;
    }

    @Step("Click on close native btn")
    public TopBar clickOnNativeCloseBtn() {
        utils.waitForElementToPresent(driver,closeNativeSheet_btn,10);
        driver.element().verifyThat(closeNativeSheet_btn).exists().perform();
        driver.element().click(closeNativeSheet_btn);
        Report.ReportManager.LogResult("micPass", "Click on close native btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on notification icon")
    public TopBar clickOnNotificationBtn() {
        driver.touch().tap(notificationIcon);
        ReportManager.LogResult("micPass", "Click on notification icon", "notification icon clicked Successfully");
        return this;
    }
    @Step("verify top bar title")
    public TopBar verifyTopBarTitle(String title) {
        driver.element().verifyThat(topBar_title).text().contains(title);
        ReportManager.LogResult("micPass", "verify top bar title", "verified Successfully");
        return this;
    }
    @Step("Check product is selected and select it if not")
    public TopBar checkAndSelectProduct(String product) throws InterruptedException {
        //productsList [All Products, Saudi Market, Investment Fund, International, Crowd Fund, Al Rajhi Mashorah]
            if (!driver.element().get().domAttribute(products_DM,"label").equalsIgnoreCase(product)) {
                selectProductOption(product);
                Thread.sleep(5000);
            }
        ReportManager.LogResult("micPass", "Check product is selected and select it if not", "clicked Successfully");
        return this;
    }
    @Step("Check product is selected and select it if not")
    public TopBar checkAndSelectProductTrader(String product) throws InterruptedException {
        //productsList [All Products, Saudi Market, Investment Fund, International, Crowd Fund, Al Rajhi Mashorah]
        driver.element().verifyThat(productsTraderDM_txt).exists().perform();
        if(!driver.element().get().domAttribute(productsTraderDM_txt,"label").equalsIgnoreCase(product)){
            selectProductTraderOption(product);
            Thread.sleep(Duration.ofSeconds(5));
        }
        ReportManager.LogResult("micPass", "Check product is selected and select it if not", "clicked Successfully");
        return this;
    }

    @Step("Check product is selected and select it if not")
    public TopBar checkAndSelectProdTrader(String product) {
        //productsList [All Products, Saudi Market, Investment Fund, International, Crowd Fund, Al Rajhi Mashorah]
        /*if(!utils.getElementAttribute(driver,productsTrader_DM,"label",10).equalsIgnoreCase(product)){

        }*/

        driver.element().verifyThat(productsTrader_DM).exists().perform();
        driver.element().click(productsTrader_DM);
       // driver.element().click(productsoptionTrader(product));
        ReportManager.LogResult("micPass", "Check product is selected and select it if not", "clicked Successfully");
        return this;
    }

    @Step("Click on download button")
    public TopBar clickOnDownloadBtn() {
        driver.element().verifyThat(downloadBtn).exists().perform();
        driver.touch().tap(downloadBtn);
        ReportManager.LogResult("micPass", "Click on download button", "download button clicked Successfully");
        return this;
    }
    @Step("Click on close button")
    public TopBar clickOnCloseBtn() {
        driver.element().verifyThat(closeBtn).exists().perform();
        driver.touch().tap(closeBtn);
        ReportManager.LogResult("micPass", "Click on close button", "close button clicked Successfully");
        return this;
    }

    @Step("Verify on voice btn")
    public TopBar verifyOnHomeScreen() throws InterruptedException {
        driver.element().verifyThat(voiceBtn).exists().perform();
        ReportManager.LogResult("micPass", "Verify on voice btn", "verified Successfully");
        return this;
    }

    @Step("Click on Profile Icon")
    public TopBar clickOnProfileIcon() throws InterruptedException {
        driver.element().verifyThat(profileIcon).exists().perform();
        driver.touch().tap(profileIcon);
        ReportManager.clickGotit();
        ReportManager.LogResult("micPass", "Click on profile icon", "profile icon clicked Successfully");
        return this;
    }

    @Step("Click on Profile Icon")
    public TopBar clickOnProfileIconIOS() throws InterruptedException {
        Thread.sleep(10000);
        new TouchAction((PerformsTouchActions) driver.getDriver())
                .tap(PointOption.point(54, 85))
                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
                .perform();
        ReportManager.LogResult("micPass", "Click on profile icon", "profile icon clicked Successfully");
        return this;
    }

    @Step("Click on search button")
    public TopBar clickOnNotificationIcon() throws InterruptedException {
        if (BaseTest.device.equalsIgnoreCase("Android")) {
            driver.touch().tap(notificationIcon);
        } else {
//            new TouchAction((PerformsTouchActions) driver.getDriver())
//                    .tap(PointOption.point(392, 85))
//                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5)))
//                    .perform();
            utils.tapByLocation(driver, 355, 83);
        }
        ReportManager.LogResult("micPass", "Click on notification button", "notification button clicked Successfully");
        return this;
    }

    @Step("Click on search button")
    public TopBar clickOnSearchBtnIOS() throws InterruptedException {
        driver.element().verifyThat(searchBtn).exists().perform();
        driver.touch().tap(searchBtn);
        ReportManager.clickGotit();
        ReportManager.LogResult("micPass", "Click on search button", "search button clicked Successfully");
        return this;
    }

    @Step("Click on search button")
    public TopBar clickOnSearchBtn() throws InterruptedException {
        driver.touch().tap(searchBtn);//.tap(gotItBtn);
        ReportManager.clickGotit();
        ReportManager.LogResult("micPass", "Click on search button", "search button clicked Successfully");
        return this;
    }

    @Step("verify on back button")
    public TopBar verifyOnAppBar() {
        driver.verifyThat().element(appBarContainter).exists().perform();
        ReportManager.LogResult("micPass", "verify existing of top bar", "top bar verified Successfully");
        return this;
    }

    @Step("Click on trade back button")
    public TopBar clickOnBackTradeBtn() {
        driver.element().verifyThat(backBtn).exists().perform();
        driver.touch().tap(backBtn);
        ReportManager.LogResult("micPass", "Click on backBtn", "backBtn Clicked Sucessfully");
        return this;
    }

    @Step("Click on back button")
    public TopBar clickOnBackBtn() {
        utils.waitForElementToPresent(driver,backBtn,10);
        driver.element().verifyThat(backBtn).exists().perform();
        driver.touch().tap(backBtn);
        ReportManager.LogResult("micPass", "Click on backBtn", "backBtn Clicked Sucessfully");
        return this;
    }

    @Step("Click on 3 dots button")
    public TopBar clickOn3DotsBtn() {
        driver.element().verifyThat(threeDotsBtn).exists().perform();
        driver.touch().tap(threeDotsBtn);
        ReportManager.LogResult("micPass", "Click on threeDotsBtn", "threeDotsBtn Clicked Sucessfully");
        return this;
    }

    @Step("Click on loyalty points icon")
    public TopBar clickOnLoyaltyPointsIcon() {
        driver.touch().tap(loyaltyIcon);
        ReportManager.LogResult("micPass", "Click on loyaltyIcon", "loyaltyIcon Clicked Sucessfully");
        return this;
    }


    @Step("Click on products DM")
    public TopBar clickOnProductsDM() {
        driver.element().verifyThat(products_DM).exists().perform();
        driver.element().click(products_DM);
        Report.ReportManager.LogResult("micPass", "Click on products DM", "Clicked Successfully");
        return this;
    }
    @Step("Click on products DM")
    public TopBar clickOnProductsTraderDM() {
        driver.element().verifyThat(productsTrader_DM).exists().perform();
        driver.element().click(productsTrader_DM);
        Report.ReportManager.LogResult("micPass", "Click on products DM", "Clicked Successfully");
        return this;
    }

    @Step("Click on products DM Trader")
    public TopBar clickOnProductsTrader() {
        driver.element().verifyThat(productsTrader_DM).exists().perform();
        driver.element().click(productsTrader_DM);
        Report.ReportManager.LogResult("micPass", "Click on products DM", "Clicked Successfully");
        return this;
    }

    @Step("Select All Products option from the products DM")
    public TopBar selectProductOption(String productName) {
        clickOnProductsDM();
        switch (productName.toLowerCase()) {
            case "all products":
                driver.element().click(productsOptions("0"));
                break;
            case "saudi market":
                driver.element().click(productsOptions("1"));
                break;
            case "investment fund":
                driver.element().click(productsOptions("2"));
                break;
            case "international":
                driver.element().click(productsOptions("3"));
                break;
            case "crowd fund":
                driver.element().click(productsOptions("4"));
                break;
            case "al rajhi mashorah":
                driver.element().click(productsOptions("5"));
                break;
            default:
                System.out.println("Invalid option: " + productName);
        }
        Report.ReportManager.LogResult("micPass", "Select All Products option from the products DM", "selected Successfully");
        return this;
    }
    @Step("Select All Products option from the products DM")
    public TopBar selectProductTraderOption(String productName) {
        clickOnProductsTraderDM();
        String label;
        switch (productName.toLowerCase()) {
            case "saudi market":
                label="Saudi Market";
                driver.element().click(productsoptionTrader("0",label));
                break;
            case "investment fund":
                label="Investment Fund";
                driver.element().click(productsoptionTrader("1",label));
                break;
            case "international":
                label="International";
                driver.element().click(productsoptionTrader("2",label));
                break;
            case "crowd fund":
                label="Crowd Investing";
                driver.element().click(productsoptionTrader("3",label));
                break;
            case "al rajhi mashorah":
                label="Al Rajhi Mashorah";
                driver.element().click(productsoptionTrader("4",label));
                break;
            default:
                System.out.println("Invalid option: " + productName);
        }
        Report.ReportManager.LogResult("micPass", "Select "+productName+" option from the products DM", "selected Successfully");
        return this;
    }


}