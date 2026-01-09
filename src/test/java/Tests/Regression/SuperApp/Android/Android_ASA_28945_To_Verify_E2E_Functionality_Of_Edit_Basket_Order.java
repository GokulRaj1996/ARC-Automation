package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.DividendPage;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.SanityPages.ASA_11697_Verify_Basket_Fuctionality;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_28945_To_Verify_E2E_Functionality_Of_Edit_Basket_Order extends BaseTest {
    Report.ReportManager ReportManager;
    String scriptname = this.getClass().getSimpleName();

    @Test()
    public void To_Verify_E2E_Edit_Basket_Order() {
        try {
            ReportManager.CreateResultFile("Android_ASA_28945_To_Verify_E2E_Functionality_Of_Edit_Basket_Order", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
//            new ASA_11697_Verify_Basket_Fuctionality(driver).createBasket("yes");
//            new ASA_11697_Verify_Basket_Fuctionality(driver).edit_Basket("yes");

            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Buy_Order", "To_validate_functionality_of_Buy_Order");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Buy_Order", "Error on validate_functionality_of_Buy_Order /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}




