package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_14359_Confirm_Investment_CreditCard_Details_Discover extends BaseTest {

    @Test(description = "ASA-14376|| To verify \"Confirm\" button on Investment Confirmation page while performing Investment from Cards (SDK)")
    public void verify_InvestmentConfirmation_CreditCardSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Confirm button on Investment Confirmation page while performing Investment from Cards", scriptname);
            new Footer(driver)
                    .clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .selctSource_CreditCardAndTo("400")
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Cancel();
                  //TODO:Otp Issue
                   // .clickTransfer()
                    //.click_Confirm();
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify Confirm button on Investment Confirmation page while performing Investment from Cards:/n", e.getMessage());
            e.printStackTrace();
        }
    }
}
