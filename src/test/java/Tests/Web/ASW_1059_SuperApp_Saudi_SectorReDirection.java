package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1059_SuperApp_Saudi_SectorReDirection extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1059_SuperApp_Saudi_SectorReDirection",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.clickSectorStock("Energy Index");
            Thread.sleep(3000);
            stockSectorPage.sectorDetailsView("Energy Index");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1059_SuperApp_Saudi_SectorReDirection",
                    "Error on ASW_1059_SuperApp_Saudi_SectorReDirection: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
