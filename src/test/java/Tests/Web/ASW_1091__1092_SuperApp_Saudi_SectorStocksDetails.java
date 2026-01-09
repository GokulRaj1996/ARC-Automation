package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_1091__1092_SuperApp_Saudi_SectorStocksDetails extends BaseTestWeb {
    @Test(priority = 1)
    public void validateConditionalOrderView() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_1091__1092_SuperApp_Saudi_SectorStocksDetails",scriptname);
            landingPage.clickStocksTab();
            stocksPage.selectSaudiFromStockView();
            stocksPage.clickSectorStock("Energy Index");
            stockSectorPage.validateStockForSector(6);
            stockSectorPage.validateStockDetailsOnSectorView(1);
            stockSectorPage.validateStockDetailsOnSectorView(2);
            stockSectorPage.validateStockDetailsOnSectorView(3);
            stockSectorPage.validateStockDetailsOnSectorView(4);
            stockSectorPage.validateStockDetailsOnSectorView(5);
            stockSectorPage.validateStockDetailsOnSectorView(6);
            if(AppEnv.equalsIgnoreCase("PROD")){
                stockSectorPage.validateViewMore(10);
            }else{
                stockSectorPage.validateViewMore(12);
            }
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_1091__1092_SuperApp_Saudi_SectorStocksDetails",
                    "Error on ASW_1091__1092_SuperApp_Saudi_SectorStocksDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
