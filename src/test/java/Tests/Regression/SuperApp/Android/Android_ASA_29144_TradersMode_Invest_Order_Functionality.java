package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29144_TradersMode_Invest_Order_Functionality extends BaseTest{


    ReportManager ReportManager;
    DiscoverPage discoverPage;
    SettingsPage settingsPage;
    PortfoliosPage portfoliosPage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Traders Mode||To verify invest order Functionality || Android")
    public void verifyInvestOrderFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            discoverPage =new DiscoverPage(driver);
            settingsPage =new SettingsPage(driver);
            portfoliosPage = new PortfoliosPage(driver);

            ReportManager.CreateResultFile("Android_ASA_29144_To_validate_functionality_of_invest_order", scriptname);
                    new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("investment fund")
                    .clickOnTradeBtn();
            new TradeInvestmentFundsPage(driver).clickOnInvestFund(0)
                    .enterAmount("invest", "10")
                    .clickOnPlaceOrderBtn()
                    .clickOnAcknowledgeBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnInvestSuccessTxt()
                    .clickOnBackToProductsButton();
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_invest_order", "To_validate_functionality_of_invest_order");
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_invest_order", "Error on validate_functionality_of_invest_order /n" + e.getMessage());
            e.printStackTrace();
        }


    }



}
