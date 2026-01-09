package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.StockTransferPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10323_Verify_Internal_Transfer;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16343_Verify_Internal_Transfer extends BaseTest {

    SuperAppLogin superapplogin;
    ASA_10323_Verify_Internal_Transfer verifyInternalStockTransfer;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void stockTransfer() {
        superapplogin = new SuperAppLogin(driver);
        verifyInternalStockTransfer = new ASA_10323_Verify_Internal_Transfer(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("Verify_Internal_Stock_Transfer", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnSaudiHoldingTransfer();
            new StockTransferPage(driver).selectPortfolio()
                    .selectStock()
                    .clickOnNextBtn()
                    .enterStock(5)
                    .clickOnNextStep2Btn()
                    .selectTransferPortfolio()
                    .clickOnConfirm()
                    .clickOnTransfer()
                    .validateFeedback();
           // verifyInternalStockTransfer.VerifyInternalStokcTransfer();
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            Report.ReportManager.LogResult("micFail", "Verify_Internal_Stock_Transfer",
                    "Error on Verify_Internal_Stock_Transfer: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
