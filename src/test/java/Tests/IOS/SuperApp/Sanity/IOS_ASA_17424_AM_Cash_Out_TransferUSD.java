package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17424_AM_Cash_Out_TransferUSD extends BaseTest {

    ReportManager reportManager;

    @Test(description = "IOS_ASA_17424_AM_Cash_Out_TransferUSD")
    public void withdrawInvestUsd() {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);

        try {
            ReportManager.CreateResultFile("IOS_ASA_17424_AM_Cash_Out_TransferUSD", scriptname);
            new HomePage(driver).clickOnUSDInvestFundsPortfolio();
            new InvestPortfolioPage(driver).
                    clickOnWithdrawIOS()
                    .selectArbAccountOption()
                    .selectArbAccountUSD();
            new CashTransfersPage(driver).enterCashAmount("1")
//                    .hideNumPad()
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
            reportManager.closeSurvey();
            new CashTransfersPage(driver).validateOnCashOut()
                    .clickOnDoneBtn()
                    .clickOnNotNowBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17424_AM_Cash_Out_TransferUSD",
                    "Error on IOS_ASA_17424_AM_Cash_Out_TransferUSD: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
