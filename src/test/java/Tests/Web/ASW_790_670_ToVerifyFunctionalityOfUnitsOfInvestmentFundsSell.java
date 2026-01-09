package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_790_670_ToVerifyFunctionalityOfUnitsOfInvestmentFundsSell extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_790_670_ToVerifyFunctionalityOfUnitsOfInvestmentFundsSell() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_790_670_ToVerifyFunctionalityOfUnitsOfInvestmentFundsSell",scriptname);
            landingPage.clickFundsTab();
            if(AppEnv.equalsIgnoreCase("SIT")){
                fundsPage.clickFirstFund("29972");
            }else{
                fundsPage.clickFirstFund("29945");
            }
            fundsPage.clickSellButton();
            fundsPage.verifyInvestmentFundDetails();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_790_670_ToVerifyFunctionalityOfUnitsOfInvestmentFundsSell",
                    "Error on ASW_790_670_ToVerifyFunctionalityOfUnitsOfInvestmentFundsSell: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
