package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.CashOverviewPage;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28938_Cash_Overview_UI extends BaseTest {

    @Test(description = "IOS_ASA_28938_Cash_Overview_UI")
    public void verifyCashOverview(){
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_28938_Cash_Overview_UI", scriptName);
            new HomePage(driver).clickOnTotalCash();
            new CashOverviewPage(driver).verifyCashOverview();
            new TopBar(driver).clickOnBackBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28938_Cash_Overview_UI",
                    "Error on IOS_ASA_28938_Cash_Overview_UI: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
