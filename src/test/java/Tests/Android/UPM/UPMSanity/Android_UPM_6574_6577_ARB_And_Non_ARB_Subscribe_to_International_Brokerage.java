package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.InternationalBrokeragePage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_6574_6577_ARB_And_Non_ARB_Subscribe_to_International_Brokerage extends BaseTest {

    ReportManager ReportManager;
    InternationalBrokeragePage InternationalBrokerage;

    @Test(description = "Subscribe_to_International_Brokerage")
    public void InternationalBrokerageMarket() {
        InternationalBrokerage = new InternationalBrokeragePage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Subscribe_to_International_Brokerage", scriptname);
//            Report.ReportManager.clickSkip();
            InternationalBrokerage.SubscribeInInternationalBrokerage();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Subscribe_to_International_Brokerage",
                    "Error on Subscribe_to_International_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
