package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.DividendPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29412_Verify_full_flow_of_Investment_Calculator extends BaseTest {
    ReportManager ReportManager;
    @Test()
    public void VerifyFullFlowOfInvestmentCalculator () {
        ReportManager=new ReportManager(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29412_Verify_full_flow_of_Investment_Calculator", scriptname);

            new DiscoverPage(driver).Click_DiscoverTab()
                    .clickOnSaudiMarketTab()
                    .clickOnInvestmentCalculatorText()
                    .clickInitialInvestmentButton()
                    .clickAdditiveButton()
                    .clickDownloadIcon();

            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To Verify FullFlow Of Investment Calculator", "Successfully Verified Scenario");
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To Verify FullFlow Of Investment Calculator", "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}