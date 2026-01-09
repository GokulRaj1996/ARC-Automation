package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29375_TraderMode_LB_To_Verify_Technical_Analysis_Widget extends BaseTest
{
    Report.ReportManager ReportManager;
    TradeSaudiMarketPage TradeSaudiMarketPage;
    String scriptname = this.getClass().getSimpleName();
    @Test()
    public void VerifyTechnicalAnalysisGauge(){
        TradeSaudiMarketPage = new TradeSaudiMarketPage(driver);
        try{
            ReportManager.CreateResultFile("Android_ASA_29375_TraderMode_LB_To_Verify_Technical_Analysis_Widget", scriptname);
            new TopBar(driver).checkAndEnableLiteMode();
            TradeSaudiMarketPage.selectBJASStock()
                    .VerifyTechnicalAnalysisWidget()
                    .ClickOnViewMore()
                    .VerifyTechinicalAnalysisGauge()
                    .ClickOnCloseBtn()
                    .ClickOnTradeViewBtn();
//                    .ClickOnTradePage();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To Verify Technical Analysis Widget and Gauge", "Verified Successfully");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify Technical Analysis Widget and Gauge", "Error on Verify Technical Analysis Widget and Gauge /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
