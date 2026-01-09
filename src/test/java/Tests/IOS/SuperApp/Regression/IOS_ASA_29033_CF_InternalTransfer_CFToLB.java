package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29033_CF_InternalTransfer_CFToLB extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_29033_CF_InternalTransfer_CFToLB", groups = {"regression"})
    public void CF_InternalTransfer_CFToLB() {
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("IOS_ASA_29033_CF_InternalTransfer_CFToLB", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("crowd fund");
            new PortfoliosPage(driver)
                    .clickOnCFPortfolio();
            new CrowdFundPage(driver)
                    .clickOnTransfer()
                    .clickOnDest()
                   // .selectSaudhiPortfolio()
                    .selectARCAccounts()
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
            //new TopBar(driver).clickOnBackBtn();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29033_CF_InternalTransfer_CFToLB",
                    "Error on IOS_ASA_29033_CF_InternalTransfer_CFToLB: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
