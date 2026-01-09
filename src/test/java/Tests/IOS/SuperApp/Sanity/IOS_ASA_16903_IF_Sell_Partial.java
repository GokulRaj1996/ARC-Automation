package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16903_IF_Sell_Partial extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Sell || To validate Partial Sell functionality for Fund - IOS View || ASA-16903")
    public void partialSell() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Investment_Funds_Sell_To_validate_Partial_Sell_functionality_for_Fund_IOS View_ASA_16903", this.getClass().getSimpleName());
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnSellBtnIOS();
            new TradeInvestmentFundsPage(driver).enterAmount("sell", "1")
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnRedeemSuccessTxt()
                    .clickOnDoneBtn();
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify Investment Funds || Sell || To validate Partial Sell functionality for Fund - IOS View || ASA-16903",
                    "Error on Verify Investment Funds || Sell || To validate Partial Sell functionality for Fund - IOS View || ASA-16903: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
