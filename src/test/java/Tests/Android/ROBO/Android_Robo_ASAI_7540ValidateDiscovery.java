package Tests.Android.ROBO;
import Pages.ROBO.Regression.Android.DiscoveryPage;
import Pages.ROBO.Regression.Android.Home_SDK;
import Pages.ROBO.SanityPages.Robo_ASAI_7540_ValidateDiscovery;
import Pages.ROBO.SanityPages.Robo_ASA_17866_VerifyAddMashorah_ARCQuickAction;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_Robo_ASAI_7540ValidateDiscovery extends BaseTest{


    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_7540_ValidateDiscovery verifyValidateDiscovery;

    @Test(priority = 1)
    public void verifyValidateDiscovery() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyValidateDiscovery = new Robo_ASAI_7540_ValidateDiscovery(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_ValidateDiscovery",scriptname);
new Footer(driver).clickOnTradeBtn("Robo");
            /*new Home_SDK(driver)
                    .click_AIRajhiMashorah();*/
            new DiscoveryPage(driver)
                    .verifyValidateDiscovery();
           // new Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS(driver)
             //       .verify_Redirect_AddPortfolio();
         // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_ValidateDiscovery",
                    "Error on Verify_Robo_ValidateDiscovery: /n" + e.getMessage());
            e.printStackTrace();

        }
    }




}
