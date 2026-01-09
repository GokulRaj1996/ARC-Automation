package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17630_InvestFunds_Verify_ManageAutoSubFunction extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether user is able to manage auto subscribe orders || IOS view|| ASA-16848")
    public void verifyOnManageAutoSubFunction() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_manage_auto_subscription_function_ASA_16848", scriptname);
            new TopBar(driver).selectProductOption("investment fund");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnInvestmentFundTab()
                    .clickOnAutoSubscription();
            new ManageAutoSubsPage(driver)
                    .editFirstAutoSubIOS()
                    .clickOnSaveBtn()
                    .clickOnTerms()
                    .validateOnSuccessTxt("Your Auto subscribe order has been successfully updated")
                    .clickOnDoneBtn();
            BaseTest.executionStatus="Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSub_function",
                    "Error on Verify_ManageAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
