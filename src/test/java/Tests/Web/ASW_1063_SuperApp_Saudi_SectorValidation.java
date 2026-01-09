package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1063_SuperApp_Saudi_SectorValidation extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1063_SuperApp_Saudi_SectorValidation",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.validateSectorOnStockPage(6);
            stocksPage.sectorDetailsForEachSector(1);
            stocksPage.sectorDetailsForEachSector(2);
            stocksPage.sectorDetailsForEachSector(3);
            stocksPage.sectorDetailsForEachSector(4);
            stocksPage.sectorDetailsForEachSector(5);
            stocksPage.clickViewMoreSector();
            stocksPage.validateSectorOnStockPage(12);
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1063_SuperApp_Saudi_SectorValidation",
                    "Error on ASW_1063_SuperApp_Saudi_SectorValidation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
