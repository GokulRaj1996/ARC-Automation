package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ReportingInvestPage {
    private SHAFT.GUI.WebDriver driver;

    public ReportingInvestPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By orders_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_if_accordion_0");
    private final By ordersPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/ordersselect_portfolio");
    private final By ordersPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/Reporting_item_picker0");
    private final By select_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button");
    private final By ordersSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button_orders_search");

    private final By autoSubscribe_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_if_accordion_1");
    private final By autoSubscribePtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/autoInvestmentselect_portfolio");
    private final By autoSubscribePtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/Reporting_item_picker0");

    private final By autoSubscribeSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button_auto_investment");

    private final By dividendList_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_if_accordion_2");
    private final By dividendListPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/dividendListselect_portfolio");
    private final By dividendListPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/Reporting_item_picker0");
    private final By dividendListSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button_dividends_list");

    private final By cashTransList_btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_if_accordion_3");
    private final By cashTransListPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/cash_transactionsselect_portfolio");
    private final By cashTransListPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/Reporting_item_picker0");
    private final By cashTransListSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/modal_first_button_cash_transactions");

    //////////// Actions //////////////

    @Step("search for orders report")
    public ReportingInvestPage ordersReport() {
        driver.element().verifyThat(orders_btn).exists().perform();
        driver.touch().tap(orders_btn)
                .tap(ordersPtf_DrpDwn)
                .tap(ordersPtfList_Value)
                .tap(select_BTN)
                .tap(ordersSearch_Btn);
        new PopUps(driver).waitForLoaderToDisappear();
        new TopBar(driver).clickOnBackBtn();
        utils.waitForElementToPresent(driver,orders_btn,10);
        driver.touch().tap(orders_btn);
        ReportManager.LogResult("micPass", "search for orders report", "searched Successfully");
        return this;
    }
    @Step("search for orders report")
    public ReportingInvestPage autoInvestmentReport() {
        driver.element().verifyThat(autoSubscribe_btn).exists().perform();
        driver.touch().tap(autoSubscribe_btn);
        driver.touch().tap(autoSubscribePtf_DrpDwn);
        utils.waitForElementToPresent(driver,autoSubscribePtfList_Value,5);
        driver.touch().tap(autoSubscribePtfList_Value)
                .tap(select_BTN)
                .tap(autoSubscribeSearch_Btn);
        //new PopUps(driver).waitForLoaderToDisappear();
        new TopBar(driver).clickOnBackBtn();
        utils.waitForElementToPresent(driver,autoSubscribe_btn,10);
        driver.touch().tap(autoSubscribe_btn);
        ReportManager.LogResult("micPass", "search for auto investment report", "searched Successfully");
        return this;
    }
    @Step("search for orders report")
    public ReportingInvestPage dividendReport() {
        driver.element().verifyThat(dividendList_btn).exists().perform();
        driver.touch().tap(dividendList_btn)
                .tap(dividendListPtf_DrpDwn)
                .tap(dividendListPtfList_Value)
                .tap(select_BTN)
                .tap(dividendListSearch_Btn);
        new PopUps(driver).waitForLoaderToDisappear();
        new TopBar(driver).clickOnBackBtn();
        utils.waitForElementToPresent(driver,dividendList_btn,10);
        driver.touch().tap(dividendList_btn);
        ReportManager.LogResult("micPass", "search for dividend report", "searched Successfully");
        return this;
    }
    @Step("search for orders report")
    public ReportingInvestPage cashTransReport() {
        driver.element().verifyThat(cashTransList_btn).exists().perform();
        driver.touch().tap(cashTransList_btn)
                .tap(cashTransListPtf_DrpDwn)
                .tap(cashTransListPtfList_Value)
                .tap(select_BTN)
                .tap(cashTransListSearch_Btn);
        new PopUps(driver).waitForLoaderToDisappear();
        new TopBar(driver).clickOnBackBtn();
        driver.touch().tap(cashTransList_btn);
        ReportManager.LogResult("micPass", "search for cash transfer report", "searched Successfully");
        return this;
    }

}


