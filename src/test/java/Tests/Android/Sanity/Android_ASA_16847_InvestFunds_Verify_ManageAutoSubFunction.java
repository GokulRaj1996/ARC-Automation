package Tests.Android.Sanity;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.Android.ManageAutoSubsPage;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16847_InvestFunds_Verify_ManageAutoSubFunction extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether user is able to manage auto subscribe orders || Android view|| ASA-16847")
    public void verifyOnManageAutoSubBtn() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_ManageAutoSub_function",scriptname);

            new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnFirstInvestPortfolio();
            new InvestPortfolioPage(driver).clickOn3dotMenu()
                    .clickOnMangeAutoSub();
            ReportManager.clickSkip();
            new OrdersPage(driver)
                    .clickOnEditAutoInvestBtn();
            new ManageAutoSubsPage(driver).enterAmount()
                    .clickOnSaveBtn()
                    .validateOnSuccessTxt()
                    .clickOnDoneBtn();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSub_function || Android view || ASA-16847",
                    "Error on Verify_ManageAutoSub_function || Android view || ASA-16847: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
