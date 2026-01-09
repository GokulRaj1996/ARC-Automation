package Tests.Regression.SuperApp.Android;



import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Pages.Regression.UCM.Android.UCM_Transaction_MasterPage;
import Pages.Superapp.Android.CashTransfersPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17703_Add_cash_from_ARB_Account_to_Alhaji_Capital_Account extends BaseTest {
    UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void AddCash_ARB_ARC() {

        UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_17703_AddCash_ARB_ARC",scriptname);
            //UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
            new TopBar(driver).checkAndDisableLiteMode();
            new CashTransfersPage(driver).CF_Tranactions("TradersMode","AddCash","ARB","ARC","Alrajhi capital account","0901","USD");
                       BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Add_Cash_ARB_Account_SAR_TO_ARB_Accounts", "Add_Cash_ARB_Account_SAR_TO_ARB_Accounts is working as expected");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "WithdrawCash",
                    "Error on WithdrawCash : /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
