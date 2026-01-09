
package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17637_InvestFunds_Switch_High_RiskFund extends BaseTest {
//    ReportManager reportManager;

    @Test(description = "switchHighFund")
    public void switchHighFund() {
//        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("switchHighFund", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("investment fund");
            new HomePage(driver).clickOnAllPortfoliosBtn();
            new PortfoliosPage(driver)
                    .clickOnInvestFundPortfolioCard()
                    .selectPortfolioCurrency("SAR");
            new InvestPortfolioPage(driver)
                    .clickOnSwitch(0);
            new SwitchPage(driver)
                    //.clickOnSwitchBox()
                    //.selectFunds(0)
                    .clickOnSwitchTo()
                    .selectFilter("High", "sar")
                    .selectFunds(0)
                    .enterSwitchAmountIOS(10)
                   // .clickOnTotalNoOfUnits()
                    .checkTermsIOS()
                    .clickOnPlaceOrderBtn()
                    .clickOnConfirmBtn()
                    .clickOnAcknowledgeBtn();
            /*ReportManager.closeSurvey();
            new SwitchPage(driver).verifyOnFeedbackSheetMessage("Your Switch Transaction has been added successfully")
                    .clickOnBackToProductsBtn();
            new Footer(driver).clickOnHome();*/
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "switchHighFund",
                    "Error on validate switchHighFund: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
