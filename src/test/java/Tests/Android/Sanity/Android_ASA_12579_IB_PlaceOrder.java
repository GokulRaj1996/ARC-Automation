package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_12579_IB_PlaceOrder;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

import org.testng.annotations.Test;

public class Android_ASA_12579_IB_PlaceOrder extends BaseTest{

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    

    ASA_12579_IB_PlaceOrder verifyIBPlaceOrder;


    @Test(priority = 1)
    public void verifyIBPlaceOrder() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyIBPlaceOrder = new ASA_12579_IB_PlaceOrder(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_IB_PlaceOrder",scriptname);
            verifyIBPlaceOrder.verifyIBPlaceOrder();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_IB_PlaceOrder",
                    "Error on Verify_IB_PlaceOrder: /n" + e.getMessage());
            e.printStackTrace();

        }
    }







}
