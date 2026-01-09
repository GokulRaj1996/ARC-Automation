package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25401_IF_CompareTwoInvestmentFunds_Functionality_FundObjectiveTab extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Functionality Of FundObjectiveTab||ASA-25401")
    public void verify_CompareTwoInvestmet() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("ComapreTwoIvestmentFunds_Functionality_FundObjectiveTab", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(1);
            new CompareFundPage(driver).click_FundObjectiveTab();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ComapreTwoIvestmentFunds_Functionality_FundObjectiveTab",
                    "Error ComapreTwoIvestmentFunds_Functionality_FundObjectiveTab: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
