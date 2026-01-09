package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.InternalTransferpage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Tests.BaseTest.driver;

public class Android_ASA_17693_IB_CashTransfer_Portfolio_Account_GreaterThanAvailableCash extends BaseTest {
    InternalTransferpage internalTransferpage;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void InternalTransfer_IB_CashTransfer_Portfolio_Account_GreaterThanAvailableCash() {

        internalTransferpage = new InternalTransferpage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17693_IB_CashTrasfer_Portfolio_Account_GreaterThanAvailabeCash", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            internalTransferpage
                    .clickOnInternalTransferButton()
                    .selectTheSourceInternationalPortfolios("International Portfolios", "InternalTransfer", "USD")
                    .selectTheSourceARC("InternalTransfer")
                    .enterAmount("high", 10)
                    .ValidateError("InternalTransfer", "Amount exceeds available cash");
            BaseTest.executionStatus="Success";
            //ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "WithdrawCash",
                    "Error on WithdrawCash : /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
