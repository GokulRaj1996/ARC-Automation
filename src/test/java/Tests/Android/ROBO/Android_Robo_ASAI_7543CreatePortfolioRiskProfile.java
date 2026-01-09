package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Pages.ROBO.SanityPages.Robo_ASAI_7543_Create_Portfolio_RiskProfile;
import Pages.ROBO.SanityPages.Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASAI_7543CreatePortfolioRiskProfile extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    Robo_ASAI_7543_Create_Portfolio_RiskProfile verifyCreatePortfolioRiskProfile;


    @Test(priority = 1)
    public void verifyCreatePortfolioRiskProfile() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyCreatePortfolioRiskProfile = new Robo_ASAI_7543_Create_Portfolio_RiskProfile(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Robo_Create_Portfolio_RiskProfile", scriptname);

            new Footer(driver)
                    .clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new GoToMashorah_Portfolio(driver)
                    .clickGotoMashorah()
                    .verify_Summary()
                    .verify_Answer_InvestmentPlan()
                    .verify_Answer_InvestmentRiskProfile()
                    .verify_PortfolioProposalAndFunding();
           // Report.ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Robo_Create_Portfolio_RiskProfile",
                    "Error on Verify_Robo_Create_Portfolio_RiskProfile: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}
