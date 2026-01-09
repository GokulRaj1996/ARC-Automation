package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.InvestmentFundsDetailsPage;
import Pages.Superapp.Android.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17573_InvestFunds_Verify_FundDetails extends BaseTest {
    ReportManager reportManager;

    @Test(description = "AM || Investment Funds details || Navigate to fund details || Android View || ASA-17573")
    public void verifyOnManageAutoSubBtn() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("AM || Investment Funds details || Navigate to fund details || Android View || ASA-17573",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnGotItBtn()
                    .clickOnExploreFundsBtn();
            new MarketsPage(driver).clickOnSkipBtn()
                    .clickOnFundCard();
            new InvestmentFundsDetailsPage(driver).verifyOnFundDetailsCard();
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail", "AM || Investment Funds details || Navigate to fund details || Android View || ASA-17573",
                    "Error on AM || Investment Funds details || Navigate to fund details || Android View || ASA-17573: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
