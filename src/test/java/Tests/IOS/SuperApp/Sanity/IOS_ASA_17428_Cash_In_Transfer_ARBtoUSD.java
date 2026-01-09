package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17428_Cash_In_Transfer_ARBtoUSD extends BaseTest {

    ReportManager reportManager;

    @Test(description = "AM || Cash transfer USD || Verify if user is able to do Fund In from ARB to USD AM Portfolio || IOS View")
    public void VerifyCashTransferUSD() {

        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Verify_AM_CashInTransferUSD", this.getClass().getSimpleName());
            new HomePage(driver).clickOnUSDInvestFundsPortfolio();
            new InvestPortfolioPage(driver).
                    clickOnAddCashIOS()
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
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AM_CashTransferUSD",
                    "Error on Verify_AM_CashTransferUSD: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
