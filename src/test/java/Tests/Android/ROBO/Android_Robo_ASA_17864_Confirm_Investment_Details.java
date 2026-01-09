package Tests.Android.ROBO;


import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17864_Confirm_Investment_Details extends BaseTest {

    @Test(description = "ASA-17864 || Robo Advisory- Confirm Investment Details")
    public void Verify_Confirm_Investment_Details() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify Robo Advisory- Confirm Investment Details", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .selctSourceAndTo_USD("200")
                    .clickTransfer()
                    .verify_ConfirmationDetails_USD()
                    .click_Cancel()
                    .selctSourceAndTo("400")
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Cancel();
            //TODO: otp issue
                    //.click_Confirm();
            BaseTest.executionStatus="Success";
           // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Robo Advisory- Confirm Investment Details:/n", e.getMessage());
            e.printStackTrace();
        }
    }
}
