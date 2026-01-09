package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29177_Trader_Mode_verify_Functionality_transfer_window_SM extends BaseTest {

    @Test(description = "IOS_ASA_29154_SaudiMarketEndtoEnd", groups = {"regression"})
    public void Trader_Mode_verify_transfer_window_SM() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29177_Verify_Functionality_transfer_window_SM", this.getClass().getSimpleName());
            new TopBar(driver).checkAndEnableLiteMode()
                    .checkAndSelectProductTrader("Saudi Market");
            new Footer(driver).clickOnPorfolios();
            new PortfoliosPage(driver)
                    .clickOnTransfer();
            new CashTransfersPage(driver)
                    .clickOnAddCash_Btn()
                    .clickOnSourceBtn()
                    .selectArbBank()
                    .clickOnDestinationBtn()
                    .selectSaudiPortfolio("0")
                    .clickOnSelectBtn()
                    .enterCashAmount("1")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
            new TopBar(driver)
                    .clickOnBackTradeBtn()
                    .clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageEndtoEnd",
                    "Error on IOS_ASA_29082_InternationalBrokerageEndtoEnd: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
