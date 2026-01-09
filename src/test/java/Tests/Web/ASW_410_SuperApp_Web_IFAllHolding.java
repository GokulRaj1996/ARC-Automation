package Tests.Web;

import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_410_SuperApp_Web_IFAllHolding extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_410_SuperApp_Web_IFAllHolding() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_410_SuperApp_Web_IFAllHolding",scriptname);
            landingPage.clickPortfoliosTab();
            portFoliosPage.validateMarketPlaceFilterButtonOnPortfolios();
            portFoliosPage.clickInvestmentFundsFolios();
            portFoliosPage.clickAllHoldingPillAM();

            portFolioSdetailsPage.validateAMAllHoldingDetails();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_410_SuperApp_Web_IFAllHolding",
                    "Error on ASW_410_SuperApp_Web_IFAllHolding: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
