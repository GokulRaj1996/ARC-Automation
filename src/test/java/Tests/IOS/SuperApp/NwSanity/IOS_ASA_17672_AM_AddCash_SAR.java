package Tests.IOS.SuperApp.NwSanity;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17672_AM_AddCash_SAR extends BaseTest {


    @Test(priority = 1, groups = {"regression"})
    public void cashTransferInvestSAR() {

        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_AM_AddCashSAR", scriptName);
            new HomePage(driver).clickOnInvestFundsTab()
                    .selectPortfolio(1);
            new InvestPortfolioPage(driver).clickOnAddCashIOS()
                    .selectArbAccount("0");
            new CashTransfersPage(driver).enterCashAmount(".01")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
            ReportManager.closeSurvey();
            new CashTransfersPage(driver).validateOnCashOut()
                    .clickOnDoneBtn()
                    .clickOnNotNowBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_AM_AddCashSAR",
                    "Error on Verify_AM_AddCashSAR: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}



