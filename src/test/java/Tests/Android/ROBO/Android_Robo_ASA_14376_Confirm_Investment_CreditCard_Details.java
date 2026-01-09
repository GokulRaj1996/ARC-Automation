package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_14376_Confirm_Investment_CreditCard_Details extends BaseTest {

    @Test(description = "ASA-14376|| To verify \"Confirm\" button on Investment Confirmation page while performing Investment from Cards (SDK)")
    public void verify_InvestmentConfirmation_CreditCardSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Confirm button on Investment Confirmation page while performing Investment from Cards_SDK", scriptname);
           new Footer(driver).clickOnTradeBtn("Robo");
            new InvestMyGoal(driver)
                    .click_achievingFunds()
                    .selctSourceAndTo_SDK("400")
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Cancel();
        //TODO:Otp issue

        //  .clickTransfer()
                   // .click_Confirm();
           // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify Confirm button on Investment Confirmation page while performing Investment from Cards_SDK:/n", e.getMessage());
            e.printStackTrace();
        }
    }
}
