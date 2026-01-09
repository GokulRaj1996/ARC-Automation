package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.SanityPages.ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen;
import Pages.Superapp.Android.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16375_IB_Verify_Portfolio_DiscoverTab extends BaseTest {
    ReportManager reportManager;
    @Test(description= "IB || Portfolio || To verify the functionality of portfolio from Discover tab || Android View")
    public void verifyInternationalPortfolios(){
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_International_Portfolio_DiscoverTab",scriptname);

            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInternationalTab().clickOnIBMyPortfolio();
            new ASA_16368_IB_FuntionalityOfPortfolio_HomeScreen(driver)
            .verify_DisplayPortfolio_Status();
            BaseTest.executionStatus="Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        }
        catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_International_Portfolio_DiscoverTab",
                    "Error on Verify_International_Portfolio_DiscoverTab: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
