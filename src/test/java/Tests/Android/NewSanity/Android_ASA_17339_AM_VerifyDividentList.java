package Tests.Android.NewSanity;

import Pages.Superapp.Android.DividendPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17339_AM_VerifyDividentList extends BaseTest {


    @Test(description = "AM || Dividend List || Verify user is having the dividend || Android View")
    public void verifyDividentList() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_DividentList", scriptName);
            new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnFirstInvestPortfolio();
            new InvestPortfolioPage(driver).clickOn3dotMenu()
                    .clickOnDividentListLink();
            new DividendPage(driver).verifyDividentList();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ErrorOnVerifyDividentList", e.getMessage());
        }
    }

}
