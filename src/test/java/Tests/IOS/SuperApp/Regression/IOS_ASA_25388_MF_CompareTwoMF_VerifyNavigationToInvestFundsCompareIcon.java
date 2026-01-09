package Tests.IOS.SuperApp.Regression;

import Helper.RandomStrings;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25388_MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon extends BaseTest {

    @Test(priority = 1)
    public void MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon", scriptname);

            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInvestTab().verifyOnInvestmentFunds().clickOnFundCard("0");
            new FundsPage(driver).clickOnCompareBtn();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon", "Error on MF_CompareTwoMF_VerifyNavigationToInvestFundsCompareIcon: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
