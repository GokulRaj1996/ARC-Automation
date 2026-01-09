package Tests.Android.Sanity;

import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.ManageAutoSubsPage;
import Pages.Superapp.IOS.OrdersPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16845_InvestFunds_Verify_ManageAutoSubBtn extends BaseTest {
    ReportManager reportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether manage auto subscription option is available when clicked on 3 dots in investment funds page || Android view || ASA-16845")
    public void verifyOnManageAutoSubBtn() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_ManageAutoSubBtn",scriptname);
            new HomePage(driver).clickOnInvestFundsTab()
                    .clickOnInvestPortfolio();
            new InvestPortfolioPage(driver).clickOn3dotMenu()
                    .clickOnMangeAutoSub();
            new OrdersPage(driver).clickOnSkipBtn();
            new ManageAutoSubsPage(driver).verifyOnAutoSubCard();
//        new TopBar(driver).clickOnBackBtn();
//        new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_ManageAutoSubBtn",
                    "Error on Verify_ManageAutoSubBtn\": /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
