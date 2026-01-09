package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.NomucActivationPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25711_LB_Market_Requests_List extends BaseTest {

    @Test(priority = 1)
    public void marketRequestsList() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25711_LB_Market_Requests_List", scriptName);
            new TopBar(driver).checkAndSelectProduct("all products");
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnNomucActivation();
            new NomucActivationPage(driver)
                    .verifyOnRequestStatus(0)
                    .verifySortingDates();
            BaseTest.executionStatus = "Success";
            new TopBar(driver).clickOnBackBtn();
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_25711_LB_Market_Requests_List"
                    , "Error on IOS_ASA_25711_LB_Market_Requests_List: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}
