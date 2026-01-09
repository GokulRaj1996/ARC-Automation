package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_739_740_SuperApp_Web_IF_AutoSubscribe extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_739_740_SuperApp_Web_IF_AutoSubscribe() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_739_740_SuperApp_Web_IF_AutoSubscribe",scriptname);
            landingPage.clickFundsTab();
            landingPage.clickStockTab();
            landingPage.clickFundsTab();
            if(AppEnv.equalsIgnoreCase("SIT")){
                fundsPage.clickFirstFund("29972");
            }else{
                fundsPage.clickFirstFund("29972");
            }

            fundsPage.clickInvestButton();


            tradePage.selectTradeValueForInvestmentForAutoSubscribe("100");
            BaseTest.executionStatus= "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_739_740_SuperApp_Web_IF_AutoSubscribe",
                    "Error on ASW_739_740_SuperApp_Web_IF_AutoSubscribe: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
