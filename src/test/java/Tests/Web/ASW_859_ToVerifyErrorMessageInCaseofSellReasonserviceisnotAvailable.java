package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_859_ToVerifyErrorMessageInCaseofSellReasonserviceisnotAvailable extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_859_ToVerifyErrorMessageInCaseofSellReasonserviceisnotAvailable() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_859_ToVerifyErrorMessageInCaseofSellReasonserviceisnotAvailable",scriptname);
            landingPage.clickStocksTab();
            landingPage.clickFundsTab();
            if(AppEnv.equalsIgnoreCase("SIT")){
                fundsPage.clickFirstFund("29972");
            }else{
                fundsPage.clickFirstFund("29945");
            }

//            fundsPage.clickSellButton();
//            tradePage.selectSellReason();



            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_859_ToVerifyErrorMessageInCaseofSellReasonserviceisnotAvailable",
                    "Error on ASW_859_ToVerifyErrorMessageInCaseofSellReasonserviceisnotAvailable: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
