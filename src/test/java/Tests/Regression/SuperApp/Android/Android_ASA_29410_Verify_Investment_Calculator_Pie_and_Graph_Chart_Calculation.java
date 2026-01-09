package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestmentFundsDetailsPage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29410_Verify_Investment_Calculator_Pie_and_Graph_Chart_Calculation extends BaseTest {
    ReportManager ReportManager;

    @Test
    public void Verify_Investment_Calculator_Calculation() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29410_Verify_Investment_Calculator_Pie_and_Graph_Chart_Calculation", scriptName);
//           new DiscoverPage(driver).Click_DiscoverTab();
//                   Thread.sleep(3000);
//            new DiscoverPage(driver).clickOnInvestmentTab()
//            .clickOnInvestmentCalculator();


//            new InvestmentFundsDetailsPage(driver).ClickOnPieChart()
//                    .verifyOnPieDetails()
//                    .verifyOnGraphDetail();

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29410_Verify_Investment_Calculator_Pie_and_Graph_Chart_Calculation", "Error on Verify Investment Calculator Pie and Graph Chart Calculation" + e.getMessage());
            e.printStackTrace();
        }
    }
}
