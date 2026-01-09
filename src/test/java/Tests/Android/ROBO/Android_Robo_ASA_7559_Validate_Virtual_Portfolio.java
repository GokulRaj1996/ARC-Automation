package Tests.Android.ROBO;

import Pages.ROBO.Regression.Android.DiscoveryPage;
import Pages.ROBO.Regression.Android.GoToMashorah_Portfolio;
import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_Robo_ASA_7559_Validate_Virtual_Portfolio extends BaseTest {

    @Test(description = "ASA-17849|| Validate the \" Virtual portfolio \" functionality")
    public void verify_CreateDraft_Portfoilo_RiskProfile() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validate the Virtual Portfolio", scriptname);
            new Footer(driver).clickOnDiscover();
            //new DiscoverPage(driver).clickOnProduct("Robo");
            new GoToMashorah_Portfolio(driver)
                    .clickGotoMashorah()
                   .verify_Summary()
                    .verify_Answer_InvestmentPlan()
                    .verify_Answer_InvestmentRiskProfile()
                    .verify_PortfolioProposalAndFunding()
                    .click_LaterBtn_Android();
          //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate the Create a Draft portfolio with risk profile:/n", e.getMessage());
            e.printStackTrace();
        }

    }
}
