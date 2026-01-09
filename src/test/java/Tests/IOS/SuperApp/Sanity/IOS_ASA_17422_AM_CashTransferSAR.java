package Tests.IOS.SuperApp.Sanity;
import Pages.Superapp.IOS.*;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17422_AM_CashTransferSAR extends BaseTest {

    Report.ReportManager reportManager;

    @Test(priority = 1)
    public void cashTransferInvestSAR() {
        String scriptname = this.getClass().getSimpleName();
        try {
            reportManager.CreateResultFile("IOS_ASA_17422_AM_CashTransferSAR", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOnAddCashIOS()
                    .selectArbAccount("0");
            new CashTransfersPage(driver).enterCashAmount(".01")
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .enterOtp();
            reportManager.closeSurvey();
            new CashTransfersPage(driver)
                    .validateOnCashOut()
                    .clickOnDoneBtn()
                    .clickOnNotNowBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            reportManager.LogResult("micFail", "IOS_ASA_17422_AM_CashTransferSAR",
                    "Error on IOS_ASA_17422_AM_CashTransferSAR: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}



