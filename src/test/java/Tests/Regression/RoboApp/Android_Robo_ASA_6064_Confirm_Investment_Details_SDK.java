package Tests.Regression.RoboApp;


import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.Regression.Android.InvestMyGoal;
//import Pages.ROBO.Robo_ASA_17864_Confirm_Investment_Details;
//import Pages.ROBO.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_6064_Confirm_Investment_Details_SDK extends BaseTest {
    @Test(description = "ASA-17867|| To verify Confirm Investment Details] - End to End Scenario (Through SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Confirm button on Investment Confirmation page while performing Investment from Accounts_SDK", scriptname);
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
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify Confirm button on Investment Confirmation page while performing Investment from Accounts_SDK:/n", e.getMessage());
            e.printStackTrace();
        }
    }


}
