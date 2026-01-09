package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25398_MF_CompareTwoMF_VerifyFunctionalityOfOverViewTab extends BaseTest {

    @Test(priority = 1)
    public void MF_CompareTwoMF_VerifyFunctionalityOfOverViewTab() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25398_MF_CompareTwoMF_VerifyFunctionalityOfOverViewTab ", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInvestTab().verifyOnInvestmentFunds().clickOnFundCard("0");
            new FundsPage(driver).clickOnCompareBtn();
            new MarketsPage(driver).clickOnFundCard("0").validateCompareFunds();
            new CompareFundsPage(driver).clickOnOverviewTab()
                    .validateOverviewTabForBothMF();

            BaseTest.executionStatus = "Success";
            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn().clickOnBackTradeBtn()
                    .clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25398_MF_CompareTwoMF_VerifyFunctionalityOfOverViewTab ", "Error on IOS_ASA_25398_MF_CompareTwoMF_VerifyFunctionalityOfOverViewTab : /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
