package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.ManageAutoSubsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17700_InvestFunds_Verify_CancelAutoSubFunction extends BaseTest {
    ReportManager reportManager;

    @Test(description = "verifyOnCancelAutoSubBtn",groups = {"regression"})
    public void verifyOnCancelAutoSubBtn() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("verifyOnCancelAutoSubBtn", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOn3dotMenuIOS()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver).clickOnCancelListedBtn()
                    .clickOnConfirmCancelListBtn()
                    .verifyOnCancelFeedBackSheet()
                    .clickOnDoneCancelBtn();
            new Footer(driver).clickOnHome()
                    .clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_CancelAutoSub_function",
                    "Error on Verify_CancelAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
