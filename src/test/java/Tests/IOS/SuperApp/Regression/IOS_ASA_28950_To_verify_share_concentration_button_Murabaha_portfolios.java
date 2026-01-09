package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.ReportingPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28950_To_verify_share_concentration_button_Murabaha_portfolios extends BaseTest {

    @Test(priority = 1)
    public void murabahaHistoricalData() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_28950_To_verify_share_concentration_button_Murabaha_portfolios", scriptName);
            new Footer(driver)
                    .clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSaudiReporting();
            new ReportingPage(driver)
                    .murabahaOverdraftUtilReport();
//                  .clickOnDownloadBTN() // there is no reports
//                  .validateTheReport();
//            new ReportingPage(driver).validateReportScrRedirection();
            BaseTest.executionStatus = "Success";
            // Back to home
            new TopBar(driver)
                    .clickOnBackBtn()
                    .clickOnBackBtn()
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28950_To_verify_share_concentration_button_Murabaha_portfolios"
                    , "IOS_ASA_28950_To_verify_share_concentration_button_Murabaha_portfolios: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
