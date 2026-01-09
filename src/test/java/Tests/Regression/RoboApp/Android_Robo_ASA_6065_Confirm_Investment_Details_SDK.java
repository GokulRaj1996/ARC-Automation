package Tests.Regression.RoboApp;


import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6065_Confirm_Investment_Details_SDK extends BaseTest {
    @Test(description = "To verify the Confirm button on Confirmation Screen (Through SDK)- Android View")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify_Confirm_button_Confirmation_Screen", scriptname);
            new Home_SDK(driver).clickQuickAction().click_AIRajhiMashorah();
            new InvestMyGoal(driver).click_achievingFunds()
                    .selctSourceAndTo_USD_SDK("200")
                    .clickTransfer()
                    .verify_ConfirmationDetails_USD()
                    .click_Cancel()
                    //TODO: Defect ID: ASA-17771--Exchange rate issue, Once its resolved We need to uncomment the following Methods
                   .selctSourceAndTo_SDK("400")
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Cancel()
                    .clickTransfer()
                    .click_Confirm();
            ReportManager.LogResult("micPass", "verify_Confirm_button_Confirmation_Screen ", "Verify_Confirm_button_Confirmation_Screen is working fine");
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_Confirm_button_Confirmation_Screena", e.getMessage());
            e.printStackTrace();
        }
    }


}
