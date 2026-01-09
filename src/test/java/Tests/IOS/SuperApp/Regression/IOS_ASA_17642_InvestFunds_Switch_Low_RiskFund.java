
package Tests.IOS.SuperApp.Regression;

import Helper.utils;
import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17642_InvestFunds_Switch_Low_RiskFund extends BaseTest {

    @Test(description = "Investment Funds || To validate Switch functionality for Low/High Risk Fund - IOS View|| ASA-16865")
    public void switchLowFund() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17642_InvestFunds_Switch_Low_RiskFund", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnInvestFundPortfolioCard()
                    .selectPortfolioCurrency("SAR");
            utils.swipeIOS(driver,"UP");
            new InvestPortfolioPage(driver)
                    .clickOnSwitch(0);
            new SwitchPage(driver)
                    //.clickOnSwitchBox()
                   // .selectFunds(0)
                    .clickOnSwitchTo()
                    .selectFilter("low","sar")
                    .selectFunds(0)
                    .enterSwitchAmountIOS(10)
                    .checkTermsIOS()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn();
            /*ReportManager.closeSurvey();
            new SwitchPage(driver).verifyOnFeedbackSheetMessage("Your Switch Transaction has been added successfully")
                    .clickOnBackToProductsBtn();
            new Footer(driver).clickOnHome();*/
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "validate Switch functionality for Low/High Risk Fund - IOS View|| ASA-16865",
                    "Error on validate Switch functionality for Low/High Risk Fund - IOS View|| ASA-16865: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
