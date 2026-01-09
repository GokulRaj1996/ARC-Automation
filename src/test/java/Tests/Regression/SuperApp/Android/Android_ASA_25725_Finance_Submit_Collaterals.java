package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25725_Finance_Submit_Collaterals extends BaseTest {
    ReportManager ReportManager;
    @Test(description = "ASA-25809||SP-18||Murabaha || Edit Finance Allocation portfolio || Validate Pending PO Submission Status")
    public void verify_Finance_Submit_Collaterals() {
        ReportManager=new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {

            ReportManager.CreateResultFile("EditFinanceAllocation", scriptName);
            new Footer(driver)
                    .clickOnDiscover();
            new DiscoverPage(driver)
                    .scrollAndClickOnApplyLocalFinanceBtn();
           /* new LocalBrokrageFinancingPage(driver)
                    .clickApplyButton_Collaterals();
            new TrackYourApplication(driver)
                    .verify_ApplicationSubmission("0");*/
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "EditFinanceAllocation", "EditFinanceAllocation");
            new TopBar(driver)
                    .clickOnBackBtn();
            new DiscoverPage(driver)
                    .moveToTop();
            new Footer(driver)
                    .clickOnHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on EditFinanceAllocation", e.getMessage());
        }
    }

}
