package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_19419_Invest_Smart_Invest extends BaseTest {

    @Test(description = "AM || Smart Invest || To verify functionality smart Investment Plan screen-IOS || ASA-19419")
    public void verifySmartInvest() throws Exception {
        try {
            ReportManager.CreateResultFile("verifySmartInvest", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnInvestmentFundTab()
                    .clickOnInvestViewMore()
                    .clickOnSmartInvestBtn();
//            new TradeInvestmentFundsPage(driver).clickOnContinueBtn()
//                    .clickOnProceedBtn()
//                    .changeSmartStrategy(1)
//                    .enterSmartAmount(10)
//                    .clickOnProceedBtn()
//                    .clickOnProceedBtn()
//                    .clickOnPlaceOrderBtn()
//                    .clickOntermsCheckBox("sell")
//                    .clickOnConfirmBtn()
//                    .enterOtp()
//                    .validateOnInvestSuccessTxt();

            new TradeInvestmentFundsPage(driver)
//                    .clickOnContinueBtn()
//                    .clickOnProceedBtn()
//                    .changeSmartStrategy(1)
                    .enterSmartAmount(10)
                    .clickOnGrowthOption()
                    .clickOnProceedBtn()
                    .clickOnNextBtn()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnFeedbackSuccessTxt("Your Investment Request has been sent successfully");
            BaseTest.executionStatus = "Success";
//            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifySmartInvest",
                    "Error on verifySmartInvest: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
