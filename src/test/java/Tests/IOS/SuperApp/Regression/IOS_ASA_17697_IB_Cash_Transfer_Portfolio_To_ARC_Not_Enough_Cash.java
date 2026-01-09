package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.CashTransfersPage;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17697_IB_Cash_Transfer_Portfolio_To_ARC_Not_Enough_Cash extends BaseTest {

    @Test(description = "IOS_ASA_17697_IB_Cash_Transfer_Portfolio_To_ARC_Not_Enough_Cash")
    public void cashTransfer() {
        try {
            ReportManager.CreateResultFile("IOS_ASA_17697_IB_Cash_Transfer_Portfolio_To_ARC_Not_Enough_Cash", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("all products");
            new HomePage(driver).clickOnTransferBtn();
            new CashTransfersPage(driver).clickOnSourceBtn()
                    .clickOnInternationalPortfolio()
                    .selectFirstPortfolio()
                    .clickOnSelectBtn()
                    .enterCashAmount("999999999999.00")
                    .clickOnDestinationBtn()
                    .clickOnArcCard()
                    .clickOnSelectBtn()
                    .validateErrorMessage()
                    .verifyTransferBtnIsDisabled();
            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            // Back to home
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17697_IB_Cash_Transfer_Portfolio_To_ARC_Not_Enough_Cash",
                    "Error on IOS_ASA_17697_IB_Cash_Transfer_Portfolio_To_ARC_Not_Enough_Cash: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
