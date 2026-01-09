package Tests.Android.NewSanity;



import Pages.Regression.UCM.Android.UCM_TransactionPage;
import Pages.Regression.UCM.Android.UCM_Transaction_MasterPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17703_Add_cash_from_ARB_Account_to_Alhaji_Capital_Account extends BaseTest {
    UCM_Transaction_MasterPage  UCMTransactionMasterPage ;
    ReportManager ReportManager;

    @Test(priority = 1)
    public void AddCash_ARB_ARC() {

        UCMTransactionMasterPage  = new UCM_Transaction_MasterPage(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_UCM_6754_AddCash_ARB_ARC",scriptname);
            //UCMTransactionMasterPage.UCM_Tranactions("PortFolioDashboard","WithDraw", "LB", "Beneficiaries", "NonARB", "Actual","NA");
            new UCM_TransactionPage(driver)
                    .clickOnAddCashButton()
                    .selectInvestScorceARBAccounts("ARB Accounts", "AddCash", "ARB Account - SAR","0")
                    .EnterTransactionAmount("AddCash")
                    .selectTheDestinationARC("AddCash")
                    .clickOnTransferCashButton()
                    .clickOnConfirmButton();
                   /* .EnterOTP("1234")
                    .ValidateTransaction("AddCash-SuperAppDashboard");*/
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "WithdrawCash",
                    "Error on WithdrawCash : /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
