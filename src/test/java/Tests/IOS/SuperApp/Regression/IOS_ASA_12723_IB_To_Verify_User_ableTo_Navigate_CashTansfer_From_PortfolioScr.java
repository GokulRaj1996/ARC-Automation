package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_12723_IB_To_Verify_User_ableTo_Navigate_CashTansfer_From_PortfolioScr extends BaseTest {

    @Test(description = "IB||Cash Transfer || To Verify user is able to navigate cash transfer from portfolio screen || ios|| ASA-12723")
    public void CashTransfer() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("To_Verify_User_ableTo_Navigate_CashTansfer_From_PortfolioScr", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInternationalTab()
                    .clickOnIBCashTransfer();
            new CashTransfersPage(driver).clickOnInternationalPortfolio().selectFirstPortfolio().enterCashAmount("1")
                    .clickOnInvsFundsPortfolio().selectFirstPortfolio().clickOnTransferBtn().clickOnConfirmBtn();
            ReportManager.closeSurvey();
            new CashTransfersPage(driver).validateOnSuccessTxt("Your cash transfer has been sent successfully");
            new InternalTransferpage(driver).clickBackToDashboardBTN();
            ReportManager.clickNotNow();
            new TopBar(driver).clickOnBackBtn();
//            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_Verify_User_ableTo_Navigate_CashTansfer_From_PortfolioScr",
                    "Error on Verify_User_ableTo_Navigate_CashTansfer_From_PortfolioScr: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
