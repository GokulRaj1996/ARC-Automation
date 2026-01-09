package Tests.Android.Sanity;
import Pages.Superapp.SanityPages.ASA_16350_SaudiMarket_OrderList_Edit;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_16350_SaudiMarket_OrderList_Edit extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16350_SaudiMarket_OrderList_Edit verifySaudiMarketOrderListEdit;

    @Test(priority = 1)
    public void verifySaudiMarketOrderListEdit() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketOrderListEdit = new ASA_16350_SaudiMarket_OrderList_Edit(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_OrderList_Edit",scriptname);
            verifySaudiMarketOrderListEdit.verifySaudiMarketOrderListEdit();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_OrderList_Edit",
                    "Error on Verify_SaudiMarket_OrderList_Edit: /n" + e.getMessage());
            e.printStackTrace();

        }
    }





}
