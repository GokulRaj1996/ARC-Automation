package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1015_SuperApp_StockDetailsInPortfoliosUnderSector extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_1015_SuperApp_StockDetailsInPortfoliosUnderSector() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1015_SuperApp_StockDetailsInPortfoliosUnderSector",scriptname);
            landingPage.clickStocksTab();
            stocksPage.clickSectorStock("Materials Index");
            stockSectorPage.selectFirstStock();
            stockSectorPage.validateHoldingDetails();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1015_SuperApp_StockDetailsInPortfoliosUnderSector",
                    "Error on ASW_1015_SuperApp_StockDetailsInPortfoliosUnderSector: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
