package Tests.IOS.ROBO.Sanity;

import Pages.Superapp.SanityPages.ASA_17077_IB_Stocks_Discover_IOS;
import Pages.ROBO.SanityPages.Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_17872_Create_DraftPortfolio_RiskProfile extends BaseTest {

    @Test(description = "ASA-17872|| Validate the \"Create a Draft portfolio with risk profile\" functionality")
    public void verify_CreateDraft_Portfoilo_RiskProfile() {
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Validate the Create a Draft portfolio with risk profile", scriptname);
            new ASA_17077_IB_Stocks_Discover_IOS(driver)
                    .clickDiscoverBtn()
                    .clickGotItBtn();
            new Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS(driver)
                    .clickGotoMashorah()
                    .verify_Summary()
                    .verify_Answer_InvestmentPlan()
                    .verify_Answer_InvestmentRiskProfile()
                    .verify_PortfolioProposalAndFunding()
                    .clickCrossIcon();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Validate the Create a Draft portfolio with risk profile:/n", e.getMessage());
            e.printStackTrace();
        }

    }
}
