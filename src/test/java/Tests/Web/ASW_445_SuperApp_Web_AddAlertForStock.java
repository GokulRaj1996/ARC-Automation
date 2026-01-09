package Tests.Web;

import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_445_SuperApp_Web_AddAlertForStock extends BaseTestWeb {
    @Test(priority = 1)
    public void asw444AllStockSorting() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_445_SuperApp_Web_AddAlertForStock",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickSaudiPortFolios();
            portFolioSdetailsPage.clickFirstPortFolio();
            holdingDetailsPage.clickThreeDotForStock("1010");
            holdingDetailsPage.clickAddAlertForStock();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_445_SuperApp_Web_AddAlertForStock",
                    "Error on ASW_445_SuperApp_Web_AddAlertForStock: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
