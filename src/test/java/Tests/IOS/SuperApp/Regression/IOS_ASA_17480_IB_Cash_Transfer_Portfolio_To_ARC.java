package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17480_IB_Cash_Transfer_Portfolio_To_ARC extends BaseTest {

    @Test(description = "IOS_ASA_17480_IB_Cash_Transfer_Portfolio_To_ARC")
    public void cashTransfer() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17480_IB_Cash_Transfer_Portfolio_To_ARC", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver).clickOnTransferBtn();
            new CashTransfersPage(driver).clickOnSourceBtn()
                    .clickOnInternationalPortfolio()
                    .selectFirstPortfolio()
                    .clickOnSelectBtn()
                    .enterCashAmount("1")
                    .clickOnDestinationBtn()
                    .clickOnArcCard()
                    .clickOnSelectBtn()
                    .clickOnTransferBtn()
                    .clickOnConfirmBtn()
                    .validateOnSuccessTxt("successfully")
                    .clickOnDoneBtn();
            ReportManager.closeSurvey();
            BaseTest.executionStatus = "Success";
//            new TopBar(driver).clickOnBackBtn();
//            new TopBar(driver).clickOnBackTradeBtn();
            // Back to home
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17480_IB_Cash_Transfer_Portfolio_To_ARC",
                    "Error on IOS_ASA_17480_IB_Cash_Transfer_Portfolio_To_ARC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
