package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25396_IF_CompareTwoInvestmentFunds_VerifyChangeSecondFund extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Verify Change Second Fund|| ASA-25396")
    public void verify_CompareTwoInvestment_EachFundInformation() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_25396_CompareTwoFunds_VerifyChangeSecondFund", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new CompareFundPage(driver).click_Change_FundSourceIcon();
            new InvestPortfolioPage(driver).selectFundCard(1);
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "CompareTwoFunds_VerifyChangeSecondFund",
                    "Error CompareTwoFunds_VerifyChangeSecondFund: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
