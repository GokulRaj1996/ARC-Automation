package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_426_429_431_SuperApp_Web_PortFolioNavigation extends BaseTestWeb {
    @Test(priority = 1)
    public void asw560AddHoldingtoWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_426_429_431_SuperApp_Web_PortFolioNavigation",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickSaudiPortFolios();
            portFoliosPage.validateSaudiMarketAllHoldingDetails();
            portFoliosPage.getSaudiMarketAllHoldingCurrency("SAR");
            portFoliosPage.getSaudiMarketAllHoldingTitle("All Holdings in Saudi Market");
            portFoliosPage.getSaudiMarketAllHoldingDifference("%");

            portFoliosPage.clickSaudiPortFoliosThreeDot();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_426_429_431_SuperApp_Web_PortFolioNavigation",
                    "Error on ASW_426_429_431_SuperApp_Web_PortFolioNavigation: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
