package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_444_SuperApp_Web_AllStockSorting extends BaseTestWeb {
    @Test
    public void asw444AllStockSorting() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("asw444AllStockSorting",scriptname);//landingPage.clickFundsTab();
            portFoliosPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickSaudiPortFolios();
            portFolioSdetailsPage.clickFirstPortFolio();
            holdingDetailsPage.clickSortingOnHolding();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "asw444AllStockSorting",
                    "Error on asw444AllStockSorting: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
