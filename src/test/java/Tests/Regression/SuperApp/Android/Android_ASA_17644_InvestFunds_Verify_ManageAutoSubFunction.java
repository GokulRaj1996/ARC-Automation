package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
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
            ReportManager.CreateResultFile("Android_ASA_17644_Verify_manage_auto_subscription_function", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new HomePage(driver)
                    .clickOnInvestFundsPortfolio();
            new InvestPortfolioPage(driver)
                    .clickOn3dotMenu()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver)
                    .verifyOnAutoSubCard()
                    .editFirstAutoSub()
                    .clickOnSaveBtn()
                    .clickOnConfirmCheckBox()
                    .clickOnConfirmButton()
                    .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSub_function",
                    "Error on Verify_ManageAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
