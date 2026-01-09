package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_448_SuperApp_Web_TradableRightsForStock extends BaseTestWeb {
    @Test(priority = 1)
    public void asw448_SuperApp_Web_TradableRightsForStock() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_448_SuperApp_Web_TradableRightsForStock",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickSaudiPortFolios();

            portFolioSdetailsPage.clickFirstPortFolio();

            holdingDetailsPage.clickThreeDotForStock("1010");

            holdingDetailsPage.clickTradableForStock();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_448_SuperApp_Web_TradableRightsForStock",
                    "Error on ASW_448_SuperApp_Web_TradableRightsForStock: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
