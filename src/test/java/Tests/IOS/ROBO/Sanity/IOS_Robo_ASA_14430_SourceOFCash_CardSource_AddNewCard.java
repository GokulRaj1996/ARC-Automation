package Tests.IOS.ROBO.Sanity;

import Pages.ROBO.SanityPages.Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_14430_SourceOfCash_CardSource_AddNewCard_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_14430_SourceOFCash_CardSource_AddNewCard extends BaseTest {

    @Test(description = "ASA-17988||[Robo][Use Cards as Source of Cash][Add New Card] - Validation - Adding MADA/Credit Cards (SDK)- Android")

    public void verify_SourceOfCash_CardSource_AddNewCard() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile(" verify_SourceOfCash_CardSource_AddNewCard", scriptName);

            new Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction(driver)
                    .clickQuickAction();
            new Robo_ASA_14316_Confirm_Investment_Details_SDK_IOS(driver)
                    .click_AIRajhiMashorah_IOS()
                    .click_achievingFunds()
                    .click_AddNewCard();
            new Robo_ASA_14430_SourceOfCash_CardSource_AddNewCard_IOS(driver)
                    .AddCard();
                            //.verify_Delete_Added_NewCreditCard_SDK();
            //new Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard(driver)
              //      .verify_Added_NewCreditCard();
            Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_SourceOfCash_CardSource_AddNewCard", e.getMessage());
            e.printStackTrace();
        }
    }

}
