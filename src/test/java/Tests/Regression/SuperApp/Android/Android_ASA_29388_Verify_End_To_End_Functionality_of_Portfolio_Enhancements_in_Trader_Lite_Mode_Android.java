package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29388_Verify_End_To_End_Functionality_of_Portfolio_Enhancements_in_Trader_Lite_Mode_Android extends BaseTest {
    ReportManager ReportManager;

    @Test
    public void verify_TradeMode_Portfolio_Enhancement() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_29388_Verify_End_To_End_Functionality_of_Portfolio_Enhancements", scriptName);
            new TopBar(driver).checkAndEnableLiteMode().selectProductTraderOption("saudi market");
            new HomePage(driver).clickOnPortfoliotab().clickOnMoreOption()
                    .clickOnportfolio_tab()
                    .clickOnapplyfinance_tab()
                    .clickOnreport_tab()
                    .clickOndetail()
                    .clickOnaddcash()
                    .clickOntransfer_btn();
            new TopBar(driver).selectProductTraderOption("investment fund");
            new HomePage(driver).clickOnportfolio_tab()
                    .Investement_MoreOptiontradermode()
                    .clickOndividendList()
                    .clickOndetail()
                    .clickOnaddcash()
                    .clickOntransfer_btn();
            new TopBar(driver).selectProductTraderOption("international");
            new HomePage(driver)
                    .International_MoreOption()
                    .clickOnaboutinternational()
                    .clickOnreport_tab()
                    .clickOntransfer_btn();
            new TopBar(driver).selectProductTraderOption("al rajhi mashorah");
            new HomePage(driver).Al_rajhi_MoreOption()
                    .clickOnreport_tab()
                    .clickOntransfer_btn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Android_ASA_29388_Verify_End_To_End_Functionality_of_Portfolio_Enhancements",
                    "Error on Android_ASA_29388_Verify_End_To_End_Functionality_of_Portfolio_Enhancements: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
