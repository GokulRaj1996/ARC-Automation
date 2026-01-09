package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25386_IF_CompareTwoInvestmentFunds extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| ASA-25386")
    public void verify_CompareTwoInvestmet() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("ComapreTwoIvestmentFunds", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).clickFirstPortfolio();
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
          // new CompareFundPage(driver).verify_Display_FundInformation_Diaplay();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Compare Investment Funds",
                    "Error Compare Investment Funds: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
