package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29400_Verify_Full_Flow_of_View_Performance_for_Saudi_Market_Holding_Stock_IOS extends BaseTest{
    ReportManager ReportManager;

    @Test
    public void verify_TradeMode_Portfolio_Enhancement() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29400_Verify_Full_Flow_of_View_Performance_for_Saudi_Market_Holding_Stock", scriptName);
            new TopBar(driver).selectProductOption("saudi market");
            new HomePage(driver).clickOnportfolio()
                    .Verifygraph()
                    .clickOndots()
                    .Verifyplchart();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29400_Verify_Full_Flow_of_View_Performance_for_Saudi_Market_Holding_Stock",
                    "Error on IOS_ASA_29400_Verify_Full_Flow_of_View_Performance_for_Saudi_Market_Holding_Stock: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
