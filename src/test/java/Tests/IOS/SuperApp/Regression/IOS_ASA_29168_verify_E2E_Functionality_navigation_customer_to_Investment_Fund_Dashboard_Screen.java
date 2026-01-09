package Tests.IOS.SuperApp.Regression;

import Helper.JsonReaderutils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29168_verify_E2E_Functionality_navigation_customer_to_Investment_Fund_Dashboard_Screen extends BaseTest {

    @Test(description = "IOS_ASA_29168_verify_E2E_customer_to_Investment_Fund_Dashboard_Screen", groups = {"regression"})
    public void navigation_customer_to_Investment_Fund_Dashboard_Screen() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29168_verify_E2E_Investment_Fund_Dashboard_Screen", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Investment Fund");
            new TradeInvestmentFundsPage(driver)
                    .validateInvestFundPage()
                    .selectInvestFund()
                    .clickInvestFund()
                    .enterAmount("Invest","10")
                    .clickOnAnywhere()
                   // .clickInvestFund()
                    .clickOnPlaceOrderBtn()
                    .TraderclickOnAcknowledgeBtn()
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnInvestSuccessTxt()
                    .clickOnBackToProductsButton();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29168_verify_E2E_customer_to_Investment_Fund_Dashboard_Screen",
                    "Error on IOS_ASA_29168_verify_E2E_customer_to_Investment_Fund_Dashboard_Screen: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
