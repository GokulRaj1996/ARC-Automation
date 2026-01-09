package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.AlertPage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17381_To_Validate_Internal_Security_Transfer_Flow extends BaseTest {
    ReportManager reportManager;

    @Test(description = "LB|| Backend || Security Transfer || Verify if user is able to do internal security transfer flow from Discover tab || IOS view || ASA-17381")
    public void Validate_Internal_Security_Trasfer_Flow() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("Validate_Internal_Security_Transfer_Flow", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            reportManager.clickGotit();
            new DiscoverPage(driver).clickOnHoldingsTransfer();


//            new TopBar(driver).clickOnBackTradeBtn();
//            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Validate_Internal_Security_Transfer_Flow",
                    "Error on Validate_Internal_Security_Transfer_Flow: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
