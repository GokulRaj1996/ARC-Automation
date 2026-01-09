package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_755_SuperApp_Web_IF_MonthlySubscription extends BaseTestWeb {
    @Test(priority = 1)
    public void renamePortFolio() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_755_SuperApp_Web_IF_MonthlySubscription",scriptname);
            landingPage.clickFundsTab();
            landingPage.clickStockTab();
            landingPage.clickFundsTab();
            if(AppEnv.equalsIgnoreCase("SIT")){
                fundsPage.clickFirstFund("29972");
            }else{
                fundsPage.clickFirstFund("29972");
            }

            fundsPage.clickInvestButton();

//            tradePage.tradeViewMonthlyView();

            tradePage.selectTradeValueForInvestmentForAutoSubscribe("100");
            BaseTest.executionStatus= "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_755_SuperApp_Web_IF_MonthlySubscription",
                    "Error on ASW_755_SuperApp_Web_IF_MonthlySubscription: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
