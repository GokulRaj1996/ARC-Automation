package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;


public class IOS_ASA_29389_Verify_end_to_end_functionality_of_Portfolio_Enhancements_in_Trader_Lite_Mode_IOS extends BaseTest {
    ReportManager ReportManager;

    @Test
    public void verify_TradeMode_Portfolio_Enhancement() {
        ReportManager = new ReportManager(driver);
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_29389_Verify_end_to_end_functionality_of_Portfolio_Enhancements", scriptName);
            new TopBar(driver).checkAndEnableLiteMode().checkAndSelectProductTrader("Saudi Market").clickOnPorfolios();;
            new HomePage(driver).clickOnPortfoliotab().clickOnMoreOption()
                    .clickOnportfolio_tab()
                    .clickOnapplyfinance_tab()
                    .clickOnreport_tab()
                    .clickOnporfoliocard()
                    .clickOnaddcash()
                    .clickOntransfer_btn();
            new TopBar(driver).checkAndSelectProductTrader("Investment Fund");
            new HomePage(driver).clickOnportfolio_tab()
                    .Investement_MoreOptiontradermode()
                    .clickOndividendList()
                    .clickOnporfoliocard()
                    .clickOnaddcash()
                    .clickOntransfer_btn();
            new TopBar(driver).checkAndSelectProductTrader("International");
            new HomePage(driver).clickOnportfolio_tab()
                    .International_MoreOption()
                    .clickOnaboutinternational()
                    .clickOnporfoliocard()
                    .clickOnaddcash()
                    .clickOntransfer_btn();
            new TopBar(driver).checkAndSelectProductTrader("Al Rajhi Mashorah");
            new HomePage(driver).Al_rajhi_MoreOption()
                    .clickOnreport_tab()
                    .clickOntransfer_btn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_29389_Verify_end_to_end_functionality_of_Portfolio_Enhancements",
                    "Error on IOS_ASA_29389_Verify_end_to_end_functionality_of_Portfolio_Enhancements: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
