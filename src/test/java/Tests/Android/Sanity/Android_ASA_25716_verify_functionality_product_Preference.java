package Tests.Android.Sanity;

import Pages.Superapp.Android.DiscoverPage;
import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.HomePage;
import Pages.Superapp.SanityPages.ASA_17595_SuperApp_LiteMode;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_25716_verify_functionality_product_Preference extends BaseTest {

    Report.ReportManager ReportManager;
    HomePage homepage;
    DiscoverPage discover;
    Footer footer;
    @Test(description = "SP 19 || Enhancement on Lite App || Verify the \"Live Market\" Contents || Android View")
    public void verify_Functionality_ActiveAlerts() {
        String scriptname = this.getClass().getSimpleName();
        ReportManager=new ReportManager(driver);
        homepage=new HomePage(driver);
        discover =new DiscoverPage(driver);
        footer=new Footer(driver);
        try {
            ReportManager.CreateResultFile("SuperApp_LiteMode", scriptname);
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            ReportManager.clickGotit();
            homepage.productPreference();
            ReportManager.navigatetoHome();
            footer.clickOnDiscover();
            discover.xyCoordinates1();
            new ASA_17595_SuperApp_LiteMode(driver)
                    .click_ProfileIcon();
            homepage.productPreference();
            ReportManager.navigatetoHome();
            footer.clickOnDiscover();
            discover.xyCoordinates1();
            ReportManager.navigatetoHome();
            //homepage.verifyDashboard();
            //new ASA_17595_SuperApp_LiteMode(driver).click_ProfileIcon();
            ReportManager.clickGotit();
            ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button",
                    "Error on SuperApp Lite: Enable or Disable from Setting_To verify user is able to view Enable or Disable toggle button: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
