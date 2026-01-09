package Tests.Web.ARCD_46839;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ARCD_46839_Web_Fund_Screener_Filters extends BaseTestWeb {

    @Test
    public void validateFundScreenerFilters() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("validateFundScreenerFilters",scriptname);
            landingPage.clickStocksScreenerTab();
            stockScreenerPage.validateSectorElement();
            stockScreenerPage.selectIF();
            stockScreenerPage.openFilter();
            stockScreenerPageFilters.validateFilters();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validateFundScreenerFilters",
                    "Error on validateFundScreenerFilters: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
