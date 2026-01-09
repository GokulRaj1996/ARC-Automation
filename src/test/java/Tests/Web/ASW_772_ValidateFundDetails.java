package Tests.Web;

import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_772_ValidateFundDetails extends BaseTestWeb {
    @Test(priority = 1)
    public void ASW_772_ValidateFundDetails() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_772_ValidateFundDetails",scriptname);
            landingPage.clickStocksTab();
            landingPage.clickFundsTab();

            if(AppEnv.equalsIgnoreCase("SIT")){
                fundsPage.clickFirstFund("29972");
            }else{
                fundsPage.clickFirstFund("29945");
            }
            fundsPage.verifyFundDetails();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_772_ValidateFundDetails",
                    "Error on ASW_772_ValidateFundDetails: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
