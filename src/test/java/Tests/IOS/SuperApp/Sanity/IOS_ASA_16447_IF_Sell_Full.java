package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16447_IF_Sell_Full extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Sell || Verify if user is able to do full sell fund - IOS view || ASA-16447")
    public void fullSell() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Investment_Funds_Sell_Verify_if_user_is_able_to_do_full_sell_fund_IOS_ASA_16447", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnSellBtnIOS();
            new TradeInvestmentFundsPage(driver).clickOnMaxBtn("sell")
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnRedeemSuccessTxt()
                    .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Investment Funds || Sell || Verify if user is able to do full sell fund - IOS view || ASA-16447",
                    "Error on Verify Investment Funds || Sell || Verify if user is able to do full sell fund - IOS view || ASA-16447: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
