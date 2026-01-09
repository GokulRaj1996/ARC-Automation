package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Pages.Superapp.SanityPages.ASA_17576_Functionality_ActiveAlert;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_LB_17710_user_View_Tasi_Nomuc_market_details extends BaseTest {
    Report.ReportManager ReportManager;
    AlertPage alertPage;
    Footer footer;
    DiscoverPage discoverPage;
    SaudiMarketPage saudiMarketPage;
    ASA_17576_Functionality_ActiveAlert functionalityActiveAlert;
    MarketsPage marketsPage;
    HomePage homePage;
    @Test(description = "LB || Verify that user can View Tasi/Nomuc market details || Android View")
    public void verify_TASI_Functions() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        alertPage = new AlertPage(driver);
        footer = new Footer(driver);
        discoverPage = new DiscoverPage(driver);
        homePage=new HomePage(driver);
        //marketsPage = new MarketsPage(driver);
        //  saudiMarketPage = new SaudiMarketPage(driver);
        try {

            ReportManager.CreateResultFile("user can View Tasi/Nomuc market details", scriptname);
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnSaudiTab()
                    .verifyOnSaudiMarketTab()
                    .clickTasiTab()
                    .selectStock("1");
            new SaudiMarketPage(driver).clickAlertIcon();
            new ASA_17576_Functionality_ActiveAlert(driver)
                    .create_NewAlert_MarketsPage();
                    //.verify_DeletePageFunctionality();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "user can View Tasi/Nomuc market details",
                    "Error on user can View Tasi/Nomuc market details: /n" + e.getMessage());
            e.printStackTrace();
        }
    }









}
