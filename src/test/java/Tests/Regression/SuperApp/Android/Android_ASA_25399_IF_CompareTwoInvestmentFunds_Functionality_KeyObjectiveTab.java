package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25399_IF_CompareTwoInvestmentFunds_Functionality_KeyObjectiveTab extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Functionality Of KeyInformationTab||ASA-25399")
    public void verify_CompareTwoInvestmet() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("ComapreTwoIvestmentFunds_Functionality_KeyInformationTab", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(1);
            new CompareFundPage(driver).click_KeyInformationTab()
                    .verify_Functionality_KeyInformationTab();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ComapreTwoIvestmentFunds_Functionality_KeyInformationTab",
                    "Error ComapreTwoIvestmentFunds_Functionality_KeyInformationTab: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
