package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.OrdersPage;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder extends BaseTest {
    ReportManager ReportManager;
    @Test()
    public void verifyOrdres_ALLProductsBitmap_EditActiveOrder() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder", scriptName);
           new OrdersPage(driver).clickOnOrder();
            new TradersModePage_SP24(driver)
                    .selectProducts("Saudi")
                    .Validate_SelectedProducts("Saudi")
                    .selectProducts("InvestmentFund")
                    .Validate_SelectedProducts("InvestmentFund")
                    .selectProducts("International")
                    .Validate_SelectedProducts("International")
                    .selectProducts("CrowdFund")
                    .Validate_SelectedProducts("CrowdFund")
                    .selectProducts("   Al Rajhi Mashorah")
                    .Validate_SelectedProducts("   Al Rajhi Mashorah");
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "Error on Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder", "Verified Successfully");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder", e.getMessage());
           e.printStackTrace();
        }
    }
}
