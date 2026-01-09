package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.CrowdFundPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28990_Invest_Crowd_Fund_Subscribe extends BaseTest {

    @Test(description = "IOS_ASA_28995_AM_Invest_Crowd_Real_State")
    public void Invest_Crowd_Fund_Subscribe() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_28995_AM_Invest_Crowd_Real_State", scriptName);
            new TopBar(driver).selectProductOption("crowd fund");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver)
                    .clickOnCrowdFundProduct(0);
            new CrowdFundPage(driver).clickOnIncreaseExpAmount()
                    .clickOnBuyBtn()
                    .clickOnInvestBtn()
                    .clickOnTerms()
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .verifyOnFeedbackMessage("Order is received")
                    .clickOnViewOrdersBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28995_AM_Invest_Crowd_Real_State",
                    "Error on IOS_ASA_28995_AM_Invest_Crowd_Real_State: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
