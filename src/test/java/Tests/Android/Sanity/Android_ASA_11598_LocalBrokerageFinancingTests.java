package Tests.Android.Sanity;

import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.LocalBrokrageFinancingPage;
import Pages.Superapp.IOS.ProductsPage;

public class Android_ASA_11598_LocalBrokerageFinancingTests extends BaseTest {

    ReportManager ReportManager;

    @Test(description = "Apply for Local Brokerage Financing | ASA-11598")
    public void applyLocalFinancing() throws Exception {
        String scriptname = this.getClass().getSimpleName();

        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Apply for Local Brokerage Financing | ASA-11598",scriptname);
            new HomePage(driver).clickOnProducts();
            new ProductsPage(driver).clickOnLocalBrokerageFinancing();
            new LocalBrokrageFinancingPage(driver).selectOverdraftProduct();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify ReInvest Dividend Button","Error on Verify ReInvest Dividend Button: /n"+e.getMessage());
            e.printStackTrace();

        }

    }


}
