package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_26364_MF_CompareTwoMF_VerifyUserSelectFundToCompare extends BaseTest {

    @Test(priority = 1)
    public void MF_CompareTwoMF_VerifyUserSelectFundToCompare() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CompareTwoMF_VerifyUserSelectFundToCompare", scriptname);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnExploreStocksBtn("invest");
            new MarketsPage(driver).clickOnInvestTab().verifyOnInvestmentFunds().clickOnFundCard("0");
            new FundsPage(driver).clickOnCompareBtn();
            new MarketsPage(driver).clickOnFundCard("0").validateCompareFunds();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn().clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CompareTwoMF_VerifyUserSelectFundToCompare", "Error on MF_CompareTwoMF_VerifyUserSelectFundToCompare: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
