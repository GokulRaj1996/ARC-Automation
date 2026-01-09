package Tests.Android.NewSanity;

import Pages.Superapp.Android.HomePage;
import Pages.Superapp.Android.InvestPortfolioPage;
import Pages.Superapp.Android.ManageAutoSubsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17644_InvestFunds_Verify_ManageAutoSubFunction extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether user is able to manage auto subscribe orders || IOS view|| ASA-16848")
    public void verifyOnManageAutoSubFunction() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_manage_auto_subscription_function_ASA_16848", scriptname);

            new HomePage(driver)
                    .clickOnInvestFundsPortfolio();
            new InvestPortfolioPage(driver)
                    .clickOn3dotMenu()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver)
                    .verifyOnAutoSubCard()
                    .editFirstAutoSub()
                    .clickOnSaveBtn();
                    /*.clickOnConfirmCheckBox()
                    .clickOnConfirmButton()
                    .clickOnDoneBtn();*/
            BaseTest.executionStatus="Success";
            //new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSub_function",
                    "Error on Verify_ManageAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
