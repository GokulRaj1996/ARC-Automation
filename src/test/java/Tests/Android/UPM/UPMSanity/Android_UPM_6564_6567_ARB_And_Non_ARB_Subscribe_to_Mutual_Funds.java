package Tests.Android.UPM.UPMSanity;

import Pages.UPM.Android.InternationalBrokeragePage;
import Pages.UPM.Android.InvestmentFundsPage;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.SkipTestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

public class Android_UPM_6564_6567_ARB_And_Non_ARB_Subscribe_to_Mutual_Funds extends BaseTest {

    ReportManager ReportManager;
    InvestmentFundsPage InvestmentFunds;
    InternationalBrokeragePage InternationalBrokerage;

    @Test(description = "Subscribe_to_Mutual_Funds")
    public void InvestmentFundsMarket() {

        InvestmentFunds = new InvestmentFundsPage(driver);

        String scriptname = this.getClass().getSimpleName();

        try {
            ReportManager.CreateResultFile("Subscribe_to_Mutual_Funds", scriptname);
//            Report.ReportManager.clickSkip();
            InvestmentFunds
                    .SubscribeInInvestmentFunds()
                    .CreatePortfolioInInvestmentFunds();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Subscribe_to_Mutual_Funds",
                    "Error on Subscribe_to_Mutual_Funds: /n" + e.getMessage());
            e.printStackTrace();
        }


    }
}
