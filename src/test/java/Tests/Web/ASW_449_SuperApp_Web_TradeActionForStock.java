package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_449_SuperApp_Web_TradeActionForStock extends BaseTestWeb {
    @Test(priority = 1)
    public void asw449_SuperApp_Web_TradeActionForStock() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_449_SuperApp_Web_TradeActionForStock",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickSaudiPortFolios();

            portFolioSdetailsPage.clickFirstPortFolio();

            holdingDetailsPage.clickThreeDotForStock("1010");

            holdingDetailsPage.clickTradeForStock();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_449_SuperApp_Web_TradeActionForStock",
                    "Error on ASW_449_SuperApp_Web_TradeActionForStock: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
