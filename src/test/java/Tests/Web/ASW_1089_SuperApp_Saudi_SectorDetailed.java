package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1089_SuperApp_Saudi_SectorDetailed extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1089_SuperApp_Saudi_SectorDetailed",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.clickSectorStock("Energy Index");
            stockSectorPage.sectorDetailsView("Energy Index");
            stockSectorPage.sectorvalueValidation("Energy Index");
            stockSectorPage.sectorVolumeValidation("Energy Index");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1089_SuperApp_Saudi_SectorDetailed",
                    "Error on ASW_1089_SuperApp_Saudi_SectorDetailed: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
