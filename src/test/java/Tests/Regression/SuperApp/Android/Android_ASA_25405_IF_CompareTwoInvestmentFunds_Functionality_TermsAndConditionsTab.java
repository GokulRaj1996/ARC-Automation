package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25405_IF_CompareTwoInvestmentFunds_Functionality_TermsAndConditionsTab extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Functionality Of TermsAndConditionsTab||ASA-25405")
    public void verify_CompareTwoInvestmet_FuntionalityOfTermsAndConditions() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("ComapreTwoIvestmentFunds_Functionality_TermsAndConditionsTab", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(1);
            new CompareFundPage(driver).click_Terms_Conditions_Tab()
                            .verify_Functionality_Terms_Condition_Tab();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ComapreTwoIvestmentFunds_Functionality_TermsAndConditionsTab",
                    "Error ComapreTwoIvestmentFunds_Functionality_TermsAndConditionsTab: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
