package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29035_CF_InternalTransfer_LBToCF extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_29035_CF_InternalTransfer_LBToCF", groups = {"regression"})
    public void CF_InternalTransfer_LBToCF() {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29035_CF_InternalTransfer_LBToCF", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("crowd fund");
            new PortfoliosPage(driver)
                    .clickOnCrowdFundPortfolioCard();
            new CrowdFundPage(driver)
                    .clickOnTransfer()
                  //  .selectSaudhiPortfolio()
                    .clickOnSwitchTransferMark()
                    .clickOnSource()
                    .internal_selectARCAccounts()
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
            ReportManager.LogResult("micFail", "IOS_ASA_29035_CF_InternalTransfer_LBToCF",
                    "Error on IOS_ASA_29035_CF_InternalTransfer_LBToCF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
