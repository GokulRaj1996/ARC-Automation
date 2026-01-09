package Tests.Android.Sanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.PortfoliosPage;
import org.testng.annotations.Test;

import Pages.Superapp.SanityPages.ASA_10114_Request_New_Portfolio;
import Report.ReportManager;
import Tests.BaseTest;

public class Android_ASA_16324_Request_New_Portfolio extends BaseTest {


    ASA_10114_Request_New_Portfolio requestnewportfolio;

    ReportManager ReportManager;

    @Test(priority = 1)
    public void verify_Request_NewPortfolio() {
        requestnewportfolio = new ASA_10114_Request_New_Portfolio(driver);
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Request_New_Portfolio", scriptname);
            new HomePage(driver).clickOnAllPortfolios();
            new PortfoliosPage(driver).clickOnNewPortfolioBtn().clickOnSaudiMarket()
                    .clickOnConfirmButton()
                    .clickOnSubmitButton();
            //  requestnewportfolio.RequestNewPortfolio();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Request_New_Portfolio", "Error on Verify_Request_New_Portfolio: /n" + e.getMessage());
            e.printStackTrace();

        }

    }


}
