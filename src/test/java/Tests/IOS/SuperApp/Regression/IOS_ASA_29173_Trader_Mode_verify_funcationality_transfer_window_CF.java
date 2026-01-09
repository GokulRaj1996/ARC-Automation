package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29173_Trader_Mode_verify_funcationality_transfer_window_CF extends BaseTest {

    @Test(description = "IOS_ASA_29173_Trader_Mode_verify_funcationality_transfer_window_CF", groups = {"regression"})
    public void SaudiMarketEndtoEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29173_Verify_funcationality_transfer_window_CF", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("crowd fund");
            new Footer(driver)
                    .clickOnPorfolios();
            new CrowdFundPage(driver).clickOnTransferTrader()
                    .clickOnSource()
                    .selectARBAccounts()
                    .clickOnselctbtn()
                    .clickOnDest()
                    .selectLBPortfolios()
                    .clickOnselctbtn()
                    .enterCashAmount("1")
                    .clickOnTransferCash()
                    .clickOnConfirm();
            new CashTransfersPage(driver).enterOtpE2E();
            new TopBar(driver)
                    .clickOnBackTradeBtn()
                    .clickOnBackTradeBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
