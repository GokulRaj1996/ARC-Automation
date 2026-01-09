package Tests.Android.NewSanity;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17601_InvestFunds_MySuitability extends BaseTest {
    ReportManager ReportManager;
    DiscoverPage discoverPage;
    Footer footer;
    HomePage homePage;
    InvestPortfolioPage investPortfolioPage;
    ManageAutoSubsPage manageAutoSubsPage;
    InvestmentFundsDetailsPage investmentFundsDetailsPage;

    @Test(description = "Investment Funds || MySuitability ||validate the My suitability | Android view|| ASA-17601")
    public void verifyOnManageAutoSubBtn() {
        ReportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        discoverPage = new DiscoverPage(driver);
        footer = new Footer(driver);
        homePage = new HomePage(driver);
        investPortfolioPage = new InvestPortfolioPage(driver);
        manageAutoSubsPage = new ManageAutoSubsPage(driver);
        investmentFundsDetailsPage = new InvestmentFundsDetailsPage(driver);
        try {

            ReportManager.CreateResultFile("Regression_ASA_17601_validate_the_My_Suitability", scriptname);
            footer.clickOnDiscover();
           // discoverPage.clickOnInvestmentTab().clickOnViewMore_Product().clickOnMySuitablityBtn();
            investmentFundsDetailsPage.clickEdit_SaveBtn()
                    .answerForTheQuestionaries(2, 1, 1, 1, 1, 1)
                    .clickEdit_SaveBtn()
                            .validateFeedBackMessage("Your Suitability Questionnaire Is Saved Successfully, Your Risk Appetite is Medium Risk");
            BaseTest.executionStatus="Success";
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Regression_ASA_17601_validate_the_My_Suitability\"",
                    "Error on Regression_ASA_17601_validate_the_My_Suitability\": /n" + e.getMessage());
            e.printStackTrace();
        }

    }
}
