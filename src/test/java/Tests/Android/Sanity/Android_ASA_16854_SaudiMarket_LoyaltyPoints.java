package Tests.Android.Sanity;

import Pages.Superapp.SanityPages.ASA_16854_SaudiMarket_LoyaltyPoints;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;
public class Android_ASA_16854_SaudiMarket_LoyaltyPoints extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16854_SaudiMarket_LoyaltyPoints verifySaudiMarketLoyaltyPoints;

    @Test(priority = 1)
    public void verifySaudiMarketLoyaltyPoints() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketLoyaltyPoints = new ASA_16854_SaudiMarket_LoyaltyPoints(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_LoyaltyPoints",scriptname);
            verifySaudiMarketLoyaltyPoints.verifySaudiMarketLoyaltyPoints();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_LoyaltyPoints",
                    "Error on Verify_SaudiMarket_LoyaltyPoints: /n" + e.getMessage());
            e.printStackTrace();

        }
    }







}
