package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25397_IF_CompareTwoInvestmentFunds_Functionality_OverviewTab extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Functionality Of OverviewTab||ASA-25397")
    public void verify_CompareTwoInvestmet() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("ComapreTwoIvestmentFunds_Functionality_OverviewTab", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(1);
            new CompareFundPage(driver).verify_Functionality_OverviewTab();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ComapreTwoIvestmentFunds_Functionality_OverviewTab",
                    "Error ComapreTwoIvestmentFunds_Functionality_OverviewTab: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
