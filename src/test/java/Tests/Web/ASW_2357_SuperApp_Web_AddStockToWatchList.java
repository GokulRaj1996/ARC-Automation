package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_2357_SuperApp_Web_AddStockToWatchList extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_2357_SuperApp_Web_AddStockToWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_2357_SuperApp_Web_AddStockToWatchList",scriptname);
            landingPage.clickStockTab();
            if (AppEnv.equalsIgnoreCase("PROD")){
                stocksPage.selectStockFromStockView("SARCO-2030");
            }else{
                stocksPage.selectStockFromStockView("SARCo-2030");
            }

            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_2357_SuperApp_Web_AddStockToWatchList",
                    "Error on ASW_2357_SuperApp_Web_AddStockToWatchList: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
