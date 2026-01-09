package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.MarketsPage;
import Pages.Superapp.Android.TradePadSaudiPage;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29424_View_Stock_List_Type_In_The_Order_Tab extends BaseTest {
    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    @Test(priority = 1)
    public void ViewStockListType() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("View_Stock_List_Type", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).clickOnSaudiTab()
                    .clickTasiTab()
                    .clickOnARCList();
            new MarketsPage(driver).selectFirstStock()
                    .clickOnTrade();
            new TradePadSaudiPage(driver).verifyListType("ARC List");
//            driver.element().click(selectStock);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "View_Stock_List_Type",
                    "Error on View_Stock_List_Type: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
