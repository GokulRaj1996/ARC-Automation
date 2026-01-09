package Tests.IOS.ROBO.Regression;


import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_6096_Confirm_screen_details_SourceCash_USD_SDK extends BaseTest {


    @Test(description = "ASA-6094|| [Robo Advisory- Confirm Investment Details] - End to End Scenario (Through SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Confirm button on Investment Confirmation page while performing Investment from Accounts_SDK", scriptname);
            //Report.ReportManager.clickSkip();
            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .clickQuickAction();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_AIRajhiMashorah_IOS()
                    .click_achievingFunds()
                    .selectviaSDK("200")
                    .clickTransfer()
                    .verify_TransferConfirmation()
                    .click_Cancel();
            // TODO: Defect ID: ASA-17771--Exchange rate issue, Once its resolved We need to uncomment the following Methods
                   // .selctSourceAndTo_SDK("400")
                  //  .clickTransfer();
                   // .verify_TransferConfirmation()
                 //   .click_Cancel()
                 //   .clickTransfer()
                 //   .click_Confirm();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify Confirm button on Investment Confirmation page while performing Investment from Accounts_SDK:/n", e.getMessage());
            e.printStackTrace();
        }
    }
}
