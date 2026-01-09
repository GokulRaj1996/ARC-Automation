package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29029_CF_InternalTransferARCToCF extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_29029_CF_InternalTransferARCToCF", groups = {"regression"})
    public void CF_InternalTransferARCToCF() {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29029_CF_InternalTransferARCToCF", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("crowd fund");
            new HomePage(driver)
                    .clickOnCrowdFundPortfolioCard();
            new CrowdFundPage(driver)
                    .clickOnTransfer()
                    .clickOnSource()
                    .internal_selectARCAccounts()
                    .clickOnDest()
                    .selectCFPortfolio()
                   // .clickOnSwitchTransferMark()
                    .enterCashAmount("1")
                    .closeNativeKeyboard()
                    .clickOnTransferCash()
                    .clickOnConfirm()
                    .validateSuccessMSG("successfully")
                    .clickOnDone();
//            new CashTransfersPage(driver).enterOtp();
            ReportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
            //new TopBar(driver).clickOnBackBtn();
            new TopBar(driver).clickOnBackBtn();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29029_CF_InternalTransferARCToCF",
                    "Error on IOS_ASA_29029_CF_InternalTransferARCToCF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
