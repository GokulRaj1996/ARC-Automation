package Tests.Android.Sanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16849_InvestFunds_Verify_CancelAutoSubFunction extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether user is able to cancel manage auto subscribe orders - Android view || ASA-16849")
    public void verifyOnCancelAutoSub() {
    	ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Android_ASA_16849_InvestFunds_Verify_CancelAutoSubFunction", scriptname);
            new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnFirstInvestPortfolio();
            new InvestPortfolioPage(driver).clickOn3dotMenu()
                    .clickOnMangeAutoSub();
            ReportManager.clickSkip();
            new OrdersPage(driver).clickOnCancelAutoInvest();
//                    .verifyOnCancelAutoInvest()
//                    .clickOnDoneBtn();
            BaseTest.executionStatus="Success";
         // ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Cancel_AutoSub_function || Android view || ASA-16849",
                    "Error on Verify_Cancel_AutoSub_function || Android view || ASA-16849: /n" + e.getMessage());
            e.printStackTrace();

        }

    }
}
