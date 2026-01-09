package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29413_Verify_Full_Flow_of_Investment_Calculator_IOS extends BaseTest {
    ReportManager ReportManager;

    @Test
    public void verify_TradeMode_Portfolio_Enhancement() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29409_Verify_Investment_Calculator_Pie_Chart_Graph_Chart", scriptName);
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .ClickOnInvenstmentCalculator()
                    .ClickOndownloadsheet()
                    .enteradditiveAmount("100")
                    .ClickOndownloadsheet();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29409_Verify_Investment_Calculator_Pie_Chart_Graph_Chart",
                    "Error on IOS_ASA_29409_Verify_Investment_Calculator_Pie_Chart_Graph_Chart: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
