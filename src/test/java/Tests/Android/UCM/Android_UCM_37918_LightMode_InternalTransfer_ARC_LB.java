package Tests.Android.UCM;


import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.TradersModePage_SP24;
import Pages.UCM.Android.TradersModePage_PortfolioPage;
import Pages.UCM.Android.UCM_6660_InternalTransfer_ARC_LB;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_UCM_37918_LightMode_InternalTransfer_ARC_LB extends BaseTest {

    UCM_6660_InternalTransfer_ARC_LB InternalTransfer_ARC_LB;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void verify_LightMode_IntTransferARC_LB() {

        InternalTransfer_ARC_LB = new UCM_6660_InternalTransfer_ARC_LB(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_UCM_37918_verify_LightMode_IntTransferARC_LB", scriptname);
          new TopBar(driver).checkAndEnableLiteMode();
            new TradersModePage_SP24(driver).clickOnPortfolioBtn();
            new TradersModePage_PortfolioPage(driver).clickOnTransferButton();
            new UCM_TransactionPage(driver).clickOnWithdraw_InternalTransfer()
                    .clickOnAddCashSourceAndSelectSRCAccount("Internal Transfer", "ARC", "None")
                    .clickOnAddCashDestinationAndSlectDestAccount("Internal Transfer", "Saudi Market Portfolios", "None", "None")
                    .EnterTransactionAmount("Internal Transfer")
                    .clickOnTransferCashButton()
                    .clickOnConfirmButton()
                    .EnterOTP("Actual");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_UCM_37918_verify_LightMode_IntTransferARC_LB",
                    "Error on Android_UCM_37918_verify_LightMode_IntTransferARC_LB: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
