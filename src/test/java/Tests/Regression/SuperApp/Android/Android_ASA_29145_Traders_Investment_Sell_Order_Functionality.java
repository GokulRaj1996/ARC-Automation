package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.SettingsPage;
import Pages.Superapp.Android.PortfoliosPage;
import Pages.Superapp.Android.TopBar;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.FundsPage;
import Pages.Superapp.Android.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_29145_Traders_Investment_Sell_Order_Functionality extends BaseTest {


    ReportManager ReportManager;
    DiscoverPage discoverPage;
    SettingsPage settingsPage;
    PortfoliosPage portfoliosPage;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "Traders Mode||To verify Create Alert Functionality || Android")
    public void verifySellOrderFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            discoverPage = new DiscoverPage(driver);
            settingsPage = new SettingsPage(driver);
            portfoliosPage = new PortfoliosPage(driver);

            ReportManager.CreateResultFile("Android_29145_To_validate_functionality_of_Sell_Order", scriptname);

            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("investment fund");
            new Footer(driver).clickOnFund_TradersMode();
            new PortfoliosPage(driver).clickOnFirstHoldingInIf()
                    .clickOnSellBtn();
            new TradeInvestmentFundsPage(driver).enterStockCount("11")
                    .clickOnSellReasonList()
                    .clickOnWalletPerformance()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnRedeemSuccessTxt();
            BaseTest.executionStatus = "Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }


}
