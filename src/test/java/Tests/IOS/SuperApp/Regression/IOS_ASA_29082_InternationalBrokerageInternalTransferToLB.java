package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29082_InternationalBrokerageInternalTransferToLB extends BaseTest {

    @Test(description = "IOS_ASA_29082_InternationalBrokerageInternalTransferToLB", groups = {"regression"})
    public void CF_InternalTransfer_IBToCF() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_29082_InternationalBrokerageInternalTransferToLB", this.getClass().getSimpleName());
            new TopBar(driver).clickOnProductsDM().checkAndSelectProduct("all products");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver).clickOnInternationalTab()
                    .clickOnInternationalBrokerageCard();
            new InternationalBrokeragePage(driver).clickOnTransfer()
                    .selectIBPortfolios()
                    .enterCashAmount("100")
                    .closeNativeKeyboard()
                    .clickOnTransferCash()
                    .clickOnConfirm();
          //            new CashTransfersPage(driver).enterOtp();
            ReportManager.closeSurvey();
            new CrowdFundPage(driver).validateSuccessMSG("success")
                    .clickOnDone();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29082_InternationalBrokerageInternalTransferToLB",
                    "Error on IOS_ASA_29082_InternationalBrokerageInternalTransferToLB: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
