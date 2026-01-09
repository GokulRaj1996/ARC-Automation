package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16398_IF_Sell_Verify_TextBox_OtherSellReason extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_16398_IF_Sell_Verify_TextBox_OtherSellReason")
    public void sellReasonTxt() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_16398_IF_Sell_Verify_TextBox_OtherSellReason", this.getClass().getSimpleName());
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnSellBtnIOS();
            new TradeInvestmentFundsPage(driver).enterAmount("sell", "1")
                    .clickOnSellReasonList()
                    .selectOtherOption();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();

        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_16398_IF_Sell_Verify_TextBox_OtherSellReason",
                    "Error on IOS_ASA_16398_IF_Sell_Verify_TextBox_OtherSellReason: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
