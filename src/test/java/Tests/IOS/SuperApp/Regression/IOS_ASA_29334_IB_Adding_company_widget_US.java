package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.Android.InternationalTradePage;
import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.MarketsPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_29334_IB_Adding_company_widget_US extends BaseTest {

    @Test(description = "ASA_29334_Adding Company Profile Widget in US Market", groups = {"regression"})
    public void verifyIbStocks() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("ASA_29334_Adding_Company_Profile_Widget_US_Market", scriptName);
            new TopBar(driver).selectProductOption("international");
            new Footer(driver).clickOnMarkets();
            new MarketsPage(driver).selectStock("1");
            new InternationalTradePage(driver)
                    .clickonMaximize()
                    .clickOnProfile()
                    .VeriryProfilrDetails();
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "verifyIbStocks",
                    "Error on verifyIbStocks: /n" + e.getMessage());
            e.printStackTrace();

        }
    }
}
