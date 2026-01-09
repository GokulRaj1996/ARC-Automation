package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.ManageAutoSubsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16850_InvestFunds_Verify_CancelAutoSubFunction extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether user is able to cancel manage auto subscribe orders - IOS view || ASA-16850")
    public void verifyOnCancelAutoSubBtn() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_cancel_auto_subscription_function_ASA_16850", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOn3dotMenuIOS()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver).clickOnCancelListedBtn()
                    .clickOnConfirmCancelListBtn()
                    .verifyOnCancelFeedBackSheet()
                    .clickOnDoneCancelBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_CancelAutoSub_function",
                    "Error on Verify_CancelAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
