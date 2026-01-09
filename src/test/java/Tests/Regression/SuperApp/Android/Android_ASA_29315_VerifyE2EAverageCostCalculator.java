package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.ExtrasPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29315_VerifyE2EAverageCostCalculator extends BaseTest {
ReportManager ReportManager;
    @Test
    public void verifyE2EAverageCostCalculator()
    {
        ReportManager=new ReportManager(driver);
        String scriptName=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("Android_ASA_29135_VerifyE2EAverageCostCalculator",scriptName);
       new TopBar(driver).checkAndDisableLiteMode();
       new Footer(driver).clickOnDiscover();
       new DiscoverPage(driver).clickOnExtras();
       new ExtrasPage(driver).clickOnAvgCalculator()
               .selectOption("AddHoldings");
       BaseTest.executionStatus="Success";
       ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail","Android_ASA_29135_VerifyE2EAverageCostCalculator","Error on Android_ASA_29135_VerifyE2EAverageCostCalculator"+e.getMessage());
            e.printStackTrace();
        }
    }

}
