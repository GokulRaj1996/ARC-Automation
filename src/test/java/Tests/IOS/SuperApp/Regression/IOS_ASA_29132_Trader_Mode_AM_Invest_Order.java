package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29132_Trader_Mode_AM_Invest_Order extends BaseTest {

    @Test(description = "IOS_ASA_29132_Trader_Mode_AM_Invest_Order", groups = {"regression"})
    public void investOrder() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29132_Trader_Mode_AM_Invest_Order", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Investment Fund")
                    .clickOnTradeBtn();
            new TradeInvestmentFundsPage(driver).clickOnInvestFund(0)
                    .enterAmount("invest", "10")
                    .clickOnPlaceOrderBtn()
                    .clickOnAcknowledgeBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnInvestSuccessTxt()
                    .clickOnBackToProductsButton();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29132_Trader_Mode_AM_Invest_Order",
                    "Error on IOS_ASA_29132_Trader_Mode_AM_Invest_Order: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
