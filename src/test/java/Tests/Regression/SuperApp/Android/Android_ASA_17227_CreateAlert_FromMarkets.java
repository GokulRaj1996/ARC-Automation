package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.*;
import Pages.Superapp.SanityPages.ASA_17101_functionalityOfDiscoverTab;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17227_CreateAlert_FromMarkets extends BaseTest {
    ReportManager ReportManager;
    AlertPage alertPage;
    Footer footer;
    DiscoverPage discoverPage;
    SaudiMarketPage saudiMarketPage;
    ASA_17576_Functionality_ActiveAlert functionalityActiveAlert;
    MarketsPage marketsPage;

    @Test(description = "ASA-17227|Saudi Market_To verify functionality of Create Active Alert from Marktes")
    public void verify_Functionality_ActiveAlerts() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        alertPage = new AlertPage(driver);
        footer = new Footer(driver);
        discoverPage = new DiscoverPage(driver);
        try {
            ReportManager.CreateResultFile("Regression_ASA_17227_Create_ActiveAlert_Markets", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .verifyOnSaudiMarketTab()
                    .clickTasiTab()
                    .selectStock("3");
            new SaudiMarketPage(driver).clickAlertIcon();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .create_NewAlert_MarketsPage()
                    .verify_DeletePageFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "saudi Market_To Verify Regression_ASA_17227_Create_ActiveAlert_Markets",
                    "Error on saudi Market_To Verify Regression_ASA_17227_Create_ActiveAlert_Markets: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
