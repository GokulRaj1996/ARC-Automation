package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.TradeInvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_19418_Invest_Functionality_Smart_Invest extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "AM || Smart Invest || To verify functionality smart Investment Plan screen-IOS || ASA-19419")
    public void verifySmartInvest() throws Exception {
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("verifySmartInvest", this.getClass().getSimpleName());
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSmartInvestBtn();
            new TradeInvestmentFundsPage(driver)
                   // .clickOnProceedBtn()
                   // .changeSmartStrategy(1)
                    .enterSmartAmount(10)
                    .select_radio()
                    .clickOnProceed()
                    .clickOnnext()
                    //.clickOnProceedBtn()
                    //.clickOnProceedBtn()
                    .clickOnPlaceOrderBtn()
                    .clickOntermsCheckBox("invest")
                    .clickOnConfirmBtn();
                  //  .enterOtp()
                    //.validateOnInvestSuccessTxt();
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifySmartInvest",
                    "Error on verifySmartInvest: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
