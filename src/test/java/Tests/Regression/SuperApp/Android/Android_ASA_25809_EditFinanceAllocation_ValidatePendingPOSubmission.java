package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25809_EditFinanceAllocation_ValidatePendingPOSubmission extends BaseTest {
    @Test(description = "ASA-25809||SP-18||Murabaha || Edit Finance Allocation portfolio || Validate Pending PO Submission Status")


    public void verifyEditFinanceAllocation() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("EditFinanceAllocation", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).scrollAndClickOnApplyLocalFinanceBtn();
            new LocalBrokrageFinancingPage(driver).clickApplyButton_LMS();
            new TrackYourApplication(driver)
                    .verify_ApplicationSubmission("0")
                    .ValidateListOfApplication();
           // writeDatainExcel("Android_ASA_25720_Verify_StatusOfPending_PO_Submission", "Pass", scriptName);
            new TrackYourApplication(driver).clickOnCancel_ApplicationProcessing(1)
                    .Verify_ConfirmationScreen_Cancel_MurabhaApplication();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
           new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
            //TODO:TestCases:ASA-17668,ASA-25720, ASA-25737, ASA-25732 are Clubbed
            writeDatainExcel("Android_ASA_17668_MurabhaApplication_PlatinumProduct", "Pass", scriptName);
            writeDatainExcel("Android_ASA_25720_Verify_StatusOfPending_PO_Submission", "Pass", scriptName);
            writeDatainExcel("Android_ASA_25732_TrackMyApplication_CancelMurabhaApplication", "Pass", scriptName);
            writeDatainExcel(" Android_ASA_25737_TrackMyApplication_ViewMurabhaApplication", "Pass", scriptName);
       writeDatainExcel("Android_ASA_25734_TrackMyApplication_ViewMurabhaApplication_FinancilaRequestView","Pass",scriptName);
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Error on EditFinanceAllocation", e.getMessage());
        }
    }


}
