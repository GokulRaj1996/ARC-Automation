package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.LocalBrokrageFinancingPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25811_Murabha_EditFinanceAllocation extends BaseTest {
ReportManager reportManager;
@Test(description = "SP-18||Murabaha || Edit Finance Allocation portfolio || Check if user is able to go to Confirm application")
    public void murabha_EditFinanaceAllocation_Confirmation() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Murabha_EditFinanaceAllocation_Confirmation", scriptname);
            new Footer(driver).clickOnDiscover();
            ReportManager.clickGotit();
            new DiscoverPage(driver)
                    .scrollAndClickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).selectOverdraftProduct();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
           writeDatainExcel("Android_ASA_25807_CreateNewMurabahaPortfolioIsClickableButton","Pass",scriptname);
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Murabha_EditFinanaceAllocation_Confirmation", "Error on applying for local financing: /n" + e.getMessage());
            e.printStackTrace();

        }
}
}
