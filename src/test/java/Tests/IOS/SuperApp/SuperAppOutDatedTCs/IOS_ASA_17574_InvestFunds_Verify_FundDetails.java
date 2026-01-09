package Tests.IOS.SuperApp.SuperAppOutDatedTCs;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.InvestmentFundsDetailsPage;
import Pages.Superapp.IOS.MarketsPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17574_InvestFunds_Verify_FundDetails extends BaseTest {
    ReportManager reportManager;

    @Test(description = "AM || Investment Funds details || Navigate to fund details || IOS View || ASA-17574")
    public void verifyOnInvestFundDetails() {
        reportManager = new ReportManager(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("AM || Investment Funds details || Navigate to fund details || IOS View || ASA-17574",scriptname);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnExploreFundsBtn();
            new MarketsPage(driver).clickOnSkipBtn()
                    .clickOnFundCard("0");
            new InvestmentFundsDetailsPage(driver).verifyOnFundDetailsCard();
            ReportManager.TestCaseExecutiveSummary();

        }catch (Exception e) {
            ReportManager.LogResult("micFail", "AM || Investment Funds details || Navigate to fund details || IOS View || ASA-17574",
                    "Error on AM || Investment Funds details || Navigate to fund details || IOS View || ASA-17574: /n" + e.getMessage());
            e.printStackTrace();

        }


    }
}
