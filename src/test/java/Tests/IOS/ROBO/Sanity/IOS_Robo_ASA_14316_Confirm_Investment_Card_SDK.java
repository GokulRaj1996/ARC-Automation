package Tests.IOS.ROBO.Sanity;

import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_14316_Confirm_Investment_Card_SDK extends BaseTest {

    @Test(description = "ASA-14316|| To verify Confirm button on Investment Confirmation page while performing Investment from Cards (SDK)")
    public void verify_InvestmentConfirmation_AccountSource() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verify Confirm button on Investment Confirmation page while performing Investment from Accounts-SDK", scriptname);
            Report.ReportManager.clickSkip();

            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .clickQuickAction();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_AIRajhiMashorah_IOS()
                    .click_achievingFunds()
                    .selctSource_CreditCardAndTo_AcheivingFunds("400")
                    .clickTransfer()
                    // .print()
                    .verify_TransferConfirmation()
                    .click_Cancel()
                    .clickTransfer()
                    .click_Confirm();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify Confirm button on Investment Confirmation page while performing Investment from Accounts_SDK:/n", e.getMessage());
            e.printStackTrace();
        }
    }

}
