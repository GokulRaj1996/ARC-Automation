package Tests.Regression.SuperApp.Android;

import Pages.Superapp.Android.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25407_IF_CompareTwoInvestmentFunds_Functionality_InvestButton_EachFund extends BaseTest {
    ReportManager ReportManager;

    @Test(description = "Compare Two Investment Funds|| Functionality Of InvestFundTab_Eachfund||ASA-25407")
    public void verify_CompareTwoInvestmet() throws Exception {
        String scriptname = this.getClass().getSimpleName();
        ReportManager = new ReportManager(driver);
        try {
            ReportManager.CreateResultFile("Android_ASA_25407_ComapreTwoIvestmentFunds_Functionality_InvestFundTab_Eachfund", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnInvestmentTab().clickOnExploreFundsBtn();
            new InvestPortfolioPage(driver).selectFundCard(0);
            new InvestmentFundsDetailsPage(driver).verify_Display_CompareBtnAndClick();
            new InvestPortfolioPage(driver).selectFundCard(1);
            new CompareFundPage(driver).verify_Functionality_Investment_Tab_EachFund();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify ComapreTwoIvestmentFunds_Functionality_InvestFundTab_Eachfund",
                    "Error ComapreTwoIvestmentFunds_Functionality_InvestFundTab_Eachfund: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}
