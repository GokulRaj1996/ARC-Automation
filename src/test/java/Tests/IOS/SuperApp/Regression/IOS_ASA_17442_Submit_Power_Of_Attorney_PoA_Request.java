package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.PowerOfAttorney;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17442_Submit_Power_Of_Attorney_PoA_Request extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Submit_Power_Of_Attorney_PoA_Request")
    public void Submit_Power_Of_Attorney_PoA_Request() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("IOS_ASA_17442_Submit_Power_Of_Attorney_PoA_Request", scriptname);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSMViewMore()
                    .clickOnPowerOfAttorney();
            new PowerOfAttorney(driver).clickOnNwRequest().clickOnProcedureDM()
                    .selectLiquidateOption().clickOnProceed()
                    .uploadReqDocs();
//            new Footer(driver).clickOnHome();
            BaseTest.executionStatus="Success";
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Submit_Power_Of_Attorney_PoA_Request",
                    "Error on Submit_Power_Of_Attorney_PoA_Request: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
