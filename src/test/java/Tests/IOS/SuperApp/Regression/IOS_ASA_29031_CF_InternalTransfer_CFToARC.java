package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29031_CF_InternalTransfer_CFToARC extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_29031_CF_InternalTransferARCToCF", groups = {"regression"})
    public void CF_InternalTransfer_CFToARC() {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29029_CF_InternalTransferARCToCF", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("crowd fund");
            new HomePage(driver)
                    .clickOnCrowdFundPortfolioCard();
            new CrowdFundPage(driver)
                    .clickOnTransfer()
                    .clickOnDest()
                    .internal_selectARCAccounts()
                    .clickOnSwitchTransferMark()
                    .enterCashAmount("1")
                    .closeNativeKeyboard()
                    .clickOnTransferCash()
                    .clickOnConfirm()
//            new CashTransfersPage(driver).enterOtp();
                    .validateSuccessMSG("successfully")
                    .clickOnDone();
            ReportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29029_CF_InternalTransferARCToCF",
                    "Error on IOS_ASA_29029_CF_InternalTransferARCToCF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
