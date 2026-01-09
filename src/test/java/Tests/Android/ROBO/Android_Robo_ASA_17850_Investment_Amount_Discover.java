package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASAI_17850_Verify_InvestmentAmount;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17850_Investment_Amount_Discover extends BaseTest {
    @Test(description = "Define & Verify Investment Amount] - End to End Scenario")
    public void verify_Validate_InvestmentAmount() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("functionality Investment", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .verifyMinimumAndMaximumAmount()
                   // .click_InvestMyGoal()
                    .selctSourceAndTo_USD("100")
                    .clickTransfer().click_Cancel();
            //TODO:otp Issue
                    //.click_Confirm();
           // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Investment", e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
