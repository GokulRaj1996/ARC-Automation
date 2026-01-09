package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.ManageAutoSubsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16846_InvestFunds_Verify_ManageAutoSubBtn extends BaseTest {
    Report.ReportManager ReportManager;

    @Test(description = "Investment Funds || Manage auto subscribe || To verify whether manage auto subscription option is available when clicked on 3 dots in investment funds page || Android view || ASA-16845")
    public void verifyOnManageAutoSubBtn() throws InterruptedException {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Verify manage auto subscription option | ASA-16846", scriptname);
            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOn3dotMenuIOS()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver).verifyOnAutoSubCardIOS();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verify manage auto subscription option", "Error on verifying manage auto subscription option: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}