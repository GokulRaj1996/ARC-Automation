package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.TopBar;
import Pages.Superapp.IOS.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_19419_Invest_Smart_Invest extends BaseTest {
    ReportManager reportManager;

    @Test(description = "SP 16 || New UI || AM || Smart Invest || To verify functionality smart Investment Plan screen-IOS || ASA-19419")
    public void verifySmartInvest() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        reportManager = new ReportManager(driver);
        try {
            reportManager.CreateResultFile("SP 16 || New UI || AM || Smart Invest || To verify functionality smart Investment Plan screen-IOS || ASA-19419", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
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
                    .clickOntermsCheckBox("sell")
                    .clickOnConfirmBtn()
                    .enterOtp()
                    .validateOnFeedbackSuccessTxt("Your Investment Request has been sent successfully");
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn().clickOnBackBtn();
            reportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            reportManager.LogResult("micFail", "Verify SP 16 || New UI || AM || Smart Invest || To verify functionality smart Investment Plan screen-IOS || ASA-19419",
                    "Error on Verify SP 16 || New UI || AM || Smart Invest || To verify functionality smart Investment Plan screen-IOS || ASA-194196: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
