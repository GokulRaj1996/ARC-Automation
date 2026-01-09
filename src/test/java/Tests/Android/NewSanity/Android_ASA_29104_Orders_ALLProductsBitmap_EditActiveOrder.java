package Tests.Android.NewSanity;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TradersModePage_SP24;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder extends BaseTest {

    @Test

    public void verifyOrdres_ALLProductsBitmap_EditActiveOrder() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder", scriptName);


            new Footer(driver).clickOnOrders();
            new TradersModePage_SP24(driver)
                    .clickOnSelectedProductsDropDown().selectProducts("Saudi")
                    .Validate_SelectedProducts("Saudi")
                    .clickOnSelectedProductsDropDown().selectProducts("InvestmentFund")
                    .Validate_SelectedProducts("InvestmentFund")
                    .clickOnSelectedProductsDropDown().selectProducts("International")
                    .Validate_SelectedProducts("International")
                    .clickOnSelectedProductsDropDown().selectProducts("CrowdFund")
                    .Validate_SelectedProducts("CrowdFund")
                    .clickOnSelectedProductsDropDown().selectProducts("   Al Rajhi Mashorah")
                    .Validate_SelectedProducts("   Al Rajhi Mashorah");
                     ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on Android_ASA_29104_Orders_ALLProductsBitmap_EditActiveOrder", e.getMessage());
           e.printStackTrace();
        }
    }
}
