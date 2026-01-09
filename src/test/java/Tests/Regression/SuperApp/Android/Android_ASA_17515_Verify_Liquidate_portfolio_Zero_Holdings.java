package Tests.Regression.SuperApp.Android;

import Helper.JsonReaderutils;
import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17515_Verify_Liquidate_portfolio_Zero_Holdings extends BaseTest {

    Report.ReportManager ReportManager;
    LiquidateHoldingsPage liquidateHoldingsPage;
    PortfoliosPage portfolio;
    @Test(description = " LB || Portfolio Verify that User can Liquidate portfolio with Zero Holdings || Android view")

    public void Zero_liquidate_portfolio() {
        ReportManager = new ReportManager(driver);
        liquidateHoldingsPage = new LiquidateHoldingsPage(driver);
        portfolio=new PortfoliosPage(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            Report.ReportManager.CreateResultFile("User_can_Liquidate_portfolio_with_Zero_Holdings",scriptname);
            new HomePage(driver).clickOnSaudiPortfolio();
            new PortfoliosPage(driver).clickOnThreeDotsBtn()
                    .clickOnLiquidatePortfolio()
                    .clickOnSelectHoldings();
            new LiquidateHoldingsPage(driver).selectHoldings(JsonReaderutils.getValueByKey("Testdata","selectHolding"))
                    .editHoldingsValues(JsonReaderutils.getValueByKey("Testdata","selectHolding"));
            BaseTest.executionStatus="Success";
            ReportManager.LogResult("micPass", "User_can_Liquidate_portfolio_with_Zero_Holdings", "User_can_Liquidate_portfolio_with_Zero_Holdings");
           // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "To verify the Liquidate_portfolio_with_Zero_holdings", " Liquidate_portfolio_with_Zero_holdings is not working /n" + e.getMessage());
        }

    }

        }
