package Tests.Android.UPM.UPMRegression;

import Pages.UPM.Android.InternationalBrokeragePage;
import Pages.UPM.Android.SaudiMarketPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_UPM_6586_ARB_LB_CreateAdditionalPortfolio extends BaseTest {


    @Test(description = "Android_UPM_6586_ARB_LB_CreateAdditionalPortfolio")
    public void UPM_6586_ARB_LB_CreateAdditionalPortfolio() {

        upmProduct_flag = true;
        String scriptName ="Android_UPM_6586_ARB_LB_CreateAdditionalPortfolio";

        try{
            Report.ReportManager.CreateResultFile("Android_UPM_6586_ARB_LB_CreateAdditionalPortfolio", scriptName);
            new SaudiMarketPage(driver).CreateAdditionalPortfolioInSaudiMarket("NotFresh");
            BaseTest.executionStatus = "Success";
            Report.ReportManager.TestCaseExecutiveSummary();
        }
        catch (Exception e)
        {
            Report.ReportManager.LogResult("micFail", "Android_UPM_6586_ARB_LB_CreateAdditionalPortfolio",
                    "Error on Android_UPM_6586_ARB_LB_CreateAdditionalPortfolio: /n" + e.getMessage());
            e.printStackTrace();
        }



    }
}
