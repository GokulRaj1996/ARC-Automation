package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29316_To_verify_end_to_end_functionality_of_Average_cost_calculator extends BaseTest {

    @Test(description = "Average Cost Calculator for Stock||Discover || Extras || Avg cost calculator || To verify end to end functionality of Average cost calculator")
    public void VerifyAverageCostCalculator() throws Exception {
        try {
            ReportManager.CreateResultFile("LB_Price_Limit_FarAway_From_Stock_Price_Range", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("all products");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnInvestmentFundTab()
                    .clickOnInternationalTab()
                    .clickOnLocalBrokerageFinanceTab()
                    .clickOnExtrasTab()
                    .clickOnExtrasViewMore()
                    .clickOnAvgCostcalculatorBtn()
                    .enterQuantity("1")
                    .enterBuyPrice("10")
                    .HideKeyboard()
                    .clickOnCalculator()
                    .clickOnSelectOption()
                    .clickOnAddPortfolio()
                    .clickOnSelectPortfolio()
                    .clickOnPortfolio()
                    .clickOnSelect()
                    .clickOnSelectStock()
                    .clickOnARAMCO()
                    .clickOnConfirmBtn()
                    .clickOnSaveBtn()
                    .clickOnCalculator()
            ;

            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Price_Limit_FarAway_From_Stock_Price_Range",
                    "Error on LB_Price_Limit_FarAway_From_Stock_Price_Range: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
