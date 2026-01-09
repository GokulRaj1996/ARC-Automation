package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29296_Trader_mode_AM_Verify_Portfolio_Value extends BaseTest {

    @Test(description = "IOS_ASA_29296_AM_Trader_mode_Verify_Portfolio_Value", groups = {"regression"})
    public void InvestmentFundEndToEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29158_InternationalBrokerageEndtoEnd", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Investment Fund");
            new Footer(driver).clickOnPorfolios();
            new PortfoliosPage(driver).clickOnTransfer().verifyPortfolioValue();
            new Footer(driver).clickOnHome();
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver).verifyPortfolioValueNormal();
            new TopBar(driver).clickOnProfileIcon();
            new Footer(driver).clickOnHome();
            new TopBar(driver).checkAndEnableLiteMode();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29296_AM_Trader_mode_Verify_Portfolio_Value",
                    "Error on IOS_ASA_29296_AM_Trader_mode_Verify_Portfolio_Value: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
