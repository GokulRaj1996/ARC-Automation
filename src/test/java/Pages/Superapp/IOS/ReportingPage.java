package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ReportingPage {
    private SHAFT.GUI.WebDriver driver;

    public ReportingPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By gainLossReport_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_0");
    private final By gainLossSelectPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_gain_loss_select_portfolio");
    private final By gainLossPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_gain_loss_select_portfolio_0");
    private final By gainLossSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_gain_loss_search");

    private final By onlineStatementReport_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_1");
    private final By onlineStatementSelectPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_online_statement_select_portfolio");
    private final By onlineStatementPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_online_statement_select_portfolio_0");
    private final By onlineStatementSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_online_statement_search");

    private final By orderSearchReport_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_2");
    private final By orderSearchSelectPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_order_search_select_portfolio");
    private final By orderSearchPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_order_search_select_portfolio_0");
    private final By orderSearchSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_order_search_search");

    private final By cashTransferReport_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_3");
    private final By cashTransferSelectPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_cash_transfer_select_portfolio");
    private final By cashTransferPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_cash_transfer_select_portfolio_0");
    private final By cashTransferSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_cash_transfer_search");

    private final By localMarketReport_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_4");
    private final By localMarketSelectPtf_DrpDwn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_local_market_transaction_select_portfolio");
    private final By localMarketPtfList_Value = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_local_market_transaction_select_portfolio_0");
    private final By localMarketSearch_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_local_market_transaction_search");

    private final By murabahaOverdraftUtil = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_main_accordion_6");
    private final By murabahaOverdraft_search = AppiumBy.accessibilityId("com.alrajhicapital:id/reporting_murabhaOverdraftUtilization_search");
    private final By murabahaOverdraft_DownloadBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_1");
    private final By portfolioReport_TXT = AppiumBy.accessibilityId("Portfolio");
    private final By reportTitle_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By viewReportBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/holistic_view_report_view_report");
    //////////// Actions //////////////

    @Step("search for gain and loss report")
    public ReportingPage gainLossReport() {
        driver.touch().tap(gainLossReport_Btn)
                .tap(gainLossSelectPtf_DrpDwn)
                .tap(gainLossPtfList_Value)
                .tap(gainLossSearch_Btn);
        ReportManager.LogResult("micPass", "search for report result", "searched Successfully");
        return this;
    }

    @Step("search for online statement report")
    public ReportingPage onlineStatementReport() {
        driver.touch().tap(onlineStatementReport_Btn)
                .tap(onlineStatementSelectPtf_DrpDwn)
                .tap(onlineStatementPtfList_Value)
                .tap(onlineStatementSearch_Btn);
        ReportManager.LogResult("micPass", "search for online statement report", "searched Successfully");
        return this;
    }
    @Step("search for order search report")
    public ReportingPage orderSearchReport() {
        driver.touch().tap(orderSearchReport_Btn)
                .tap(orderSearchSelectPtf_DrpDwn)
                .tap(orderSearchPtfList_Value)
                .tap(orderSearchSearch_Btn);
        ReportManager.LogResult("micPass", "search for online statement report", "searched Successfully");
        return this;
    }
    @Step("search for cash transfer report")
    public ReportingPage cashTransferReport() {
        driver.touch().tap(cashTransferReport_Btn)
                .tap(cashTransferSelectPtf_DrpDwn)
                .tap(cashTransferPtfList_Value)
                .tap(cashTransferSearch_Btn);
        ReportManager.LogResult("micPass", "search for cash transfer report", "searched Successfully");
        return this;
    }
    @Step("search for local market report")
    public ReportingPage localMarketReport() {
        driver.touch().tap(localMarketReport_Btn)
                .tap(localMarketSelectPtf_DrpDwn)
                .tap(localMarketPtfList_Value)
                .tap(localMarketSearch_Btn);
        ReportManager.LogResult("micPass", "search for local market report", "searched Successfully");
        return this;
    }

    @Step("search for murabaha overdraft report")
    public ReportingPage murabahaOverdraftUtilReport() {
        driver.element().verifyThat(murabahaOverdraftUtil).exists().perform();
        driver.touch().tap(murabahaOverdraftUtil)
                .tap(murabahaOverdraft_search);
        ReportManager.LogResult("micPass", "search for murabaha overdraft report", "searched Successfully");
        return this;
    }
    @Step("click on view more report")
    public ReportingPage clickOnViewReportBtn() {
        driver.element().verifyThat(viewReportBtn).exists().perform();
        driver.element().click(viewReportBtn);
        new PopUps(driver).waitForLoaderToDisappear();
        ReportManager.LogResult("micPass", "click on view more report", "clicked Successfully");
        return this;
    }

    @Step("Click on Download button")
    public ReportingPage clickOnDownloadBTN() throws InterruptedException {
        driver.element().verifyThat(murabahaOverdraft_DownloadBtn).exists().perform();
        driver.touch().tap(murabahaOverdraft_DownloadBtn);
        utils.tapByLocation(driver, 313, 275);
        ReportManager.LogResult("micPass", "Click on Download button", "Clicked Successfully");
        return this;
    }

    @Step("Validate that the report has been opened")
    public ReportingPage validateTheReport() {
        driver.element().verifyThat(portfolioReport_TXT).text().isEqualTo("Portfolio");
        ReportManager.LogResult("micPass", "Validate that the report has been opened", "Validated Successfully");
        return this;
    }

    @Step("Validate that the user redirected to Reports screen")
    public ReportingPage validateReportScrRedirection() {
        driver.element().verifyThat(reportTitle_TXT).text().contains("Report");
        ReportManager.LogResult("micPass", "Validate that the user redirected to Reports screen", "Validated Successfully");
        return this;
    }

    @Step("search for murabaha overdraft report")
    public ReportingPage verifyMurabahaOverdraftReport() {
        driver.touch().tap(murabahaOverdraftUtil)
                .tap(murabahaOverdraft_search);
        ReportManager.LogResult("micPass", "search for murabaha overdraft report", "searched Successfully");
        return this;
    }


}


