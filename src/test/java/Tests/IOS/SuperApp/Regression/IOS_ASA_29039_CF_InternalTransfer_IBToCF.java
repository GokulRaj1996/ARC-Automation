package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29039_CF_InternalTransfer_IBToCF extends BaseTest {

    @Test(description = "IOS_ASA_29039_CF_InternalTransfer_IBToCF", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29039_CF_InternalTransfer_IBToCF", this.getClass().getSimpleName());
            new TopBar(driver)
                    .selectProductOption("crowd fund");
            new PortfoliosPage(driver)
                    .clickOnCrowdFundPortfolioCard();
            new CrowdFundPage(driver)
                     .clickOnTransfer()
                    .clickOnDest()
                    .selectIBPortfolios()
                    .clickOnSwitchTransferMark()
                    .enterCashAmount("1")
                    .closeNativeKeyboard()
                    .clickOnTransferCash()
                    .clickOnConfirm();
//            new CashTransfersPage(driver).enterOtp();
            new CrowdFundPage(driver)
                    .validateSuccessMSG("successfully")
                    .clickOnDone();
            ReportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29039_CF_InternalTransfer_IBToCF",
                    "Error on IOS_ASA_29039_CF_InternalTransfer_IBToCF: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
