package Tests.IOS.SuperApp.Sanity;

import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.HomePage;
import Pages.Superapp.IOS.InvestPortfolioPage;
import Pages.Superapp.IOS.ManageAutoSubsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_16848_InvestFunds_Verify_ManageAutoSubFunction extends BaseTest {
    ReportManager reportManager;

    @Test(description = "IOS_ASA_16848_InvestFunds_Verify_ManageAutoSubFunction")
    public void verifyOnManageAutoSubFunction() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_16848_InvestFunds_Verify_ManageAutoSubFunction", scriptname);

            new HomePage(driver).clickOnInvestFundsPortfolioIOS();
            new InvestPortfolioPage(driver).clickOn3dotMenuIOS()
                    .clickOnMangeAutoSub();
            new ManageAutoSubsPage(driver).editFirstAutoSubIOS()
                    .clickOnSaveBtn()
                    .clickOnTerms()
                    .validateOnSuccessTxt("Your Auto subscribe order has been successfully updated")
                    .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_16848_InvestFunds_Verify_ManageAutoSubFunction",
                    "Error on Verify_ManageAutoSub_function: /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
