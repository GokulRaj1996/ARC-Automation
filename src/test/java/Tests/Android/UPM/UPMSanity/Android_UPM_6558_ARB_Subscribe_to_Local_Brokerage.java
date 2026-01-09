package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_6558_ARB_Subscribe_to_Local_Brokerage extends BaseTest {

    ReportManager ReportManager;
    SaudiMarketPage SaudiMarket;
    InternationalBrokeragePage InternationalBrokerage;

    @Test(description = "UPM-6538 ARB [Saudi] onboarding End-to-End flow")
    public void UPM_6558_ARB_Subscribe_to_Local_Brokerage() {

        SaudiMarket = new SaudiMarketPage(driver);

        String scriptname ="Android_UPM_6558_ARB_Subscribe_to_Local_Brokerage";

        try{
            ReportManager.CreateResultFile("Android_UPM_6558_ARB_Subscribe_to_Local_Brokerage", scriptname);
//            Report.ReportManager.clickSkip();
            SaudiMarket.CheckAutoSubscribeInSaudiMarket();
            SaudiMarket.CreateAdditionalPortfolioInSaudiMarket("Fresh");
            ReportManager.TestCaseExecutiveSummary();
        }
        catch (Exception e)
        {
            ReportManager.LogResult("micFail", "Android_UPM_6558_ARB_Subscribe_to_Local_Brokerage",
                    "Error on Android_UPM_6558_ARB_Subscribe_to_Local_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }



    }
}
