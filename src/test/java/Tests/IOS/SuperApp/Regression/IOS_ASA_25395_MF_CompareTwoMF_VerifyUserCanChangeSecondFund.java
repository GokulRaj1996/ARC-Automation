package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25395_MF_CompareTwoMF_VerifyUserCanChangeSecondFund extends BaseTest {

    @Test(priority = 1)
    public void MF_CompareTwoMF_VerifyUserCanChangeSecondFund() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon", scriptname);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentFundTab().clickOnExploreStocksBtn("invest");
            new MarketsPage(driver).verifyOnInvestmentFunds().clickOnFundCard("0");
            new FundsPage(driver).clickOnCompareBtn();
            new MarketsPage(driver).clickOnFundCard("0").validateCompareFunds();
            new CompareFundsPage(driver).clickOnDownArrowBtn();
            new MarketsPage(driver).clickOnFundCard("1");
            BaseTest.executionStatus = "Success";

            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn().clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon", "Error on MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIconn: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
