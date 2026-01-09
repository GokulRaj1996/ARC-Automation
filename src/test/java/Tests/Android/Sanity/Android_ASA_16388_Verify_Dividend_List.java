package Tests.Android.Sanity;

import Pages.Superapp.Android.DividendPage;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_16388_Verify_Dividend_List;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16388_Verify_Dividend_List extends BaseTest {

    SuperAppLogin superapplogin;
    ReportManager ReportManager;
    ASA_16388_Verify_Dividend_List verifydivident;


    @Test(priority = 1)
    public void VerifyDividentList() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
      //  verifydivident = new ASA_16388_Verify_Dividend_List(driver);

        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Divident_list", scriptname);

            new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnFirstInvestPortfolio();
            new InvestPortfolioPage(driver).clickOn3dotMenu()
                    .clickOnDividentListLink();
            new DividendPage(driver).verifyDividentList();

            //verifydivident.verifydividentlist();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify Divident List", "Error on Verify Divident List: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
