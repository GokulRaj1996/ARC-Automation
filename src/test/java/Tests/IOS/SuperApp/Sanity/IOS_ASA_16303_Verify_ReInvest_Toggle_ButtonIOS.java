package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import org.testng.annotations.Test;

import Report.ReportManager;
import Tests.BaseTest;

public class IOS_ASA_16303_Verify_ReInvest_Toggle_ButtonIOS extends BaseTest {

    @Test(priority = 1,groups = {"sanity"})
    public void VerifyReInvestToggleButton() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_16303_Verify_ReInvest_Toggle_ButtonIOS", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInvestTab()
                    .clickOnFundCard("0");
            new InvestmentFundsDetailsPage(driver).clickOnInvestBtn();
            new TradeInvestmentFundsPage(driver).clickOnReinvestToggle();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ReInvest Dividend Button", "Error on Verify ReInvest Dividend Button: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
