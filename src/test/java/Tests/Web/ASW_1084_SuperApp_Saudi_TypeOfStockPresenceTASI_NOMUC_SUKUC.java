package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1084_SuperApp_Saudi_TypeOfStockPresenceTASI_NOMUC_SUKUC extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1084_SuperApp_Saudi_TypeOfStockPresenceTASI_NOMUC_SUKUC",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.validateTasiNomucSukukPresence();


            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1084_SuperApp_Saudi_TypeOfStockPresenceTASI_NOMUC_SUKUC",
                    "Error on ASW_1084_SuperApp_Saudi_TypeOfStockPresenceTASI_NOMUC_SUKUC: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
