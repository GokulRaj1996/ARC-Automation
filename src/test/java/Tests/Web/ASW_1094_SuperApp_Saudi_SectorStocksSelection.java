package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1094_SuperApp_Saudi_SectorStocksSelection extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1094_SuperApp_Saudi_SectorStocksSelection",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.clickSectorStock("Energy Index");
            stockSectorPage.selectFirstStock();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1094_SuperApp_Saudi_SectorStocksSelection",
                    "Error on ASW_1094_SuperApp_Saudi_SectorStocksSelection: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
