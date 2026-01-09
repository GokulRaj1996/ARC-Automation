package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17724_IB_Display_International_Brokerage_Portfolios_List extends BaseTest {

    @Test(description = "CashTransfer", groups = {"regression"})
    public void verifyInternationalList() throws Exception {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_17724_IB_Display_International_Brokerage_Portfolios_List", scriptName);
            new TopBar(driver).clickOnProfileIcon();
            new Profile_SettingsPage(driver).clickOnLiteModeToggle();
            ReportManager.clickSkip();
            new TopBar(driver).checkAndSelectProductTrader("International");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnSaudiMarketTab().clickOnInternationalTab().clickOnMyInternationaltPortfoliosBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_17724_IB_Display_International_Brokerage_Portfolios_List",
                    "Error on IOS_ASA_17724_IB_Display_International_Brokerage_Portfolios_List: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
