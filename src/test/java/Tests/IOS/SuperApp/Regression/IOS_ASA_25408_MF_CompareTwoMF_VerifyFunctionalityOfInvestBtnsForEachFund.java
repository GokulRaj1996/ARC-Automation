package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25408_MF_CompareTwoMF_VerifyFunctionalityOfInvestBtnsForEachFund extends BaseTest {

    @Test(priority = 1)
    public void MF_CompareTwoMF_VerifyFunctionalityOfInvestBtnsForEachFund() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25408_MF_CompareTwoMF_VerifyFunctionalityOfInvestBtnsForEachFund ", scriptName);
            new TopBar(driver).selectProductOption("investment fund");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnInvestFundTab()
                    .verifyOnInvestmentFunds()
                    .clickOnFundCard("0");
            new FundsPage(driver).clickOnCompareBtn();
            new MarketsPage(driver).clickOnFundCard("0").validateCompareFunds();
            new CompareFundsPage(driver).clickOnInvestBtn("0");
            new TradeInvestmentFundsPage(driver).validatePlaceOrderBtnExist();
            new TopBar(driver).clickOnBackTradeBtn();
            new CompareFundsPage(driver).clickOnInvestBtn("1");
            new TradeInvestmentFundsPage(driver).validatePlaceOrderBtnExist();
            BaseTest.executionStatus = "Success";

            //BackToHome
            new TopBar(driver).clickOnBackTradeBtn()
                    .clickOnBackTradeBtn()
                    .clickOnBackTradeBtn()
                    .clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "MF_CompareTwoMF_VerifyFunctionalityOfInvestBtnsForEachFund ", "Error on MF_CompareTwoMF_VerifyFunctionalityOfInvestBtnsForEachFund : /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
