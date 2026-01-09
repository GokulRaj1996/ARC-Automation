package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25965_Murabaha_Historical_Data_ReportingScreen extends BaseTest {

    @Test(priority = 1)
    public void murabahaHistoricalData() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25965_Murabaha_Historical_Data_ReportingScreen", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver)
                    .clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnSaudiReporting();
           /* new ReportingPage(driver)
                    .murabahaOverdraftUtilReport()
                  .clickOnDownloadBTN()
                  .validateTheReport();
            new TopBar(driver).clickOnBackBtn();
            new ReportingPage(driver).validateReportScrRedirection();*/
            BaseTest.executionStatus = "Success";
            // Back to home
            new TopBar(driver)
                    .clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25965_Murabaha_Historical_Data_ReportingScreen"
                    , "Error on IOS_ASA_25965_Murabaha_Historical_Data_ReportingScreen: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
