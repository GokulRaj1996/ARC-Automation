package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25482_verify_functionality_Performance_forecast_chart extends BaseTest {
    ReportManager reportManager;

    @Test(description = "SP-16||New UI || AM || Smart Invest || To verify functionality of Performance forecast chart - Android View")
    public void functionality_Performance_forecast_chart() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_functionality_Performance_forecast_chart", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSmartInvest()
                     .performanceChart();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "verify_functionality_Performance_forecast_chart", "verify_functionality_Performance_forecast_chart");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();


        }
        catch (Exception e) {
            ReportManager.LogResult("micFail", "AM || Investment Funds details || Navigate to fund details || Android View || ASA-17573",
                    "Error on AM || Investment Funds details || Navigate to fund details || Android View || ASA-17573: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
