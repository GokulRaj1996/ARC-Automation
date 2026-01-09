package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29147_Trader_Mode_AM_IFSellWorkflow extends BaseTest {

    @Test(description = "IOS_ASA_29147_IFSellWorkflow", groups = {"regression"})
    public void SaudiMarketEndtoEnd() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29147_IFSellWorkflow", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).enableLiteMode();
            new TopBar(driver).clickOnProductsTrader()
                    .checkAndSelectProductTrader("1");
            new Footer(driver).clickOnPorfolios();
            new PortfoliosPage(driver).clickOnFirstHoldingInIf();
            new FundsPage(driver).clickSellButton();
            new TradeInvestmentFundsPage(driver).enterStockCount("11")
                    .clickSelectSellReason()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnFeedbackSuccessTxt("Your redemption has been successfully");
            new Footer(driver).clickOnHome()
                    .clickOnHome();
//            BaseTest.executionStatus = "Success";
//            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29147_IFSellWorkflow",
                    "Error on IOS_ASA_29147_IFSellWorkflow: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
