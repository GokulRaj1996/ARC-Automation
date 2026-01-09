package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25392_IF_CompareTwoInvestmentFunds_Verify_EachFundInformation extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Verify Each Fund Information|| ASA-25392")
    public void verify_CompareTwoInvestment_EachFundInformation() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("CompareTwoFunds_EachFundsInforamtion", scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(1);
           new CompareFundPage(driver).verify_Display_FundInformation_Diaplay();

            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify CompareTwoFunds_EachFundsInforamtion",
                    "Error CompareTwoFunds_EachFundsInforamtion: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
