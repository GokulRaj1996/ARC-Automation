package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

public class ASW_678_SuperApp_Web_IF_SuccessMSG extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_678_SuperApp_Web_IF_SuccessMSG() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_678_SuperApp_Web_IF_SuccessMSG",scriptname);
            landingPage.clickStockTab();
            landingPage.clickFundsTab();
            if(AppEnv.equalsIgnoreCase("SIT")){
                fundsPage.clickFirstFund("29972");
            }else{
                fundsPage.clickFirstFund("29972");
            }
            fundsPage.validateFundView();
            fundsPage.clickInvestButton();

            tradePage.tradeView();
            tradePage.selectTradeValueForInvestment();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_678_SuperApp_Web_IF_SuccessMSG",
                    "Error on ASW_678_SuperApp_Web_IF_SuccessMSG: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
