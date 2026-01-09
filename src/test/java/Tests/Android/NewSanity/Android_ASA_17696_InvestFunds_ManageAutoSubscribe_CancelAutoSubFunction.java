package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.ManageAutoSubsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17696_InvestFunds_ManageAutoSubscribe_CancelAutoSubFunction extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "verifyOnCancelAutoSubBtn", groups = {"regression"})
    public void verifyOnCancelAutoSubBtn() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_cancel_auto_subscription_function_ASA_17696", scriptname);
            new HomePage(driver)
                    .clickOnInvestFundsPortfolio();
            new InvestPortfolioPage(driver)
                    .clickOn3dotMenu()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver)
                    .verifyOnAutoSubCard()
                    .editFirstAutoSub()
                    .clickOnSaveBtn();
            // .clickOnDeleteSubscribe();
            //.clickOnConfirmCancelAutoSubBtn()
                BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_CancelAutoSub_function",
                    "Error on Verify_CancelAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
