package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.InvestMyGoal;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.ROBO.SanityPages.Robo_ASA_17864_Confirm_Investment_Details;
import Pages.ROBO.SanityPages.Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_17989_SourceOFCash_CardSource_AddNewCard_Discover extends BaseTest {

    @Test(description = "ASA-17988||[Robo][Use Cards as Source of Cash][Add New Card] - Validation - Adding MADA/Credit Cards (SDK)- Android")

    public void verify_SourceOfCash_CardSource_AddNewCard() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile(" verify_SourceOfCash_CardSource_AddNewCard", scriptName);

            new Footer(driver)
                    .clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new InvestMyGoal(driver)
                    .click_InvestMyGoal()
                    .selctSourceCreditCard();
            new Robo_ASA_17988_SourceOFCash_CardSource_AddNewCard(driver)
                    .AddCard()
                    .verify_Delete_Added_NewCreditCard_Discover();
          //  Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify_SourceOfCash_CardSource_AddNewCard", e.getMessage());
            e.printStackTrace();
        }
    }

}
