package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_29169_Traders_Investment_Funds_E2E_Functionality extends BaseTest{

    ReportManager ReportManager;
    SettingsPage settingsPage;
    PortfoliosPage portfoliosPage;

    HomePage homePage;
    String scriptname = this.getClass().getSimpleName();
    @Test(description = "Saudi Market||To verify Place Buy Market Order Functionality || Android")
    public void verifyInvestmentFundFunctionality() {
        try {

            ReportManager = new ReportManager(driver);
            settingsPage =new SettingsPage(driver);
            homePage = new HomePage(driver);
            portfoliosPage = new PortfoliosPage(driver);

            ReportManager.CreateResultFile("Android_ASA_29169_To_validate_functionality_of_Sell_Order", scriptname);

            new TopBar(driver).checkAndEnableLiteMode()
                    .selectProductTraderOption("investment fund");
            homePage.verifyMainSections();
            homePage.ClickOnPortfolio1();
           new FundsPage(driver).ClickOnSellBtn();
            portfoliosPage.ClickOnInvestBtn();


            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "To_validate_functionality_of_Sell_Order", "To_validate_functionality_of_Sell_Order");
            ReportManager.TestCaseExecutiveSummary();


        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To_validate_functionality_of_Sell_Order", "Error on validate_functionality_of_Sell_Order /n" + e.getMessage());
            e.printStackTrace();
        }


    }



}
