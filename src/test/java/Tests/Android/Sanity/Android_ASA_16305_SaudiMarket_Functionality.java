package Tests.Android.Sanity;


import Pages.Superapp.SanityPages.ASA_16305_SaudiMarket_Functionality;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_16305_SaudiMarket_Functionality extends BaseTest {

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_16305_SaudiMarket_Functionality verifySaudiMarketFunctionality;

    @Test(priority = 1)
    public void verifySaudiMarketFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifySaudiMarketFunctionality = new ASA_16305_SaudiMarket_Functionality(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_SaudiMarket_Functionality",scriptname);
            verifySaudiMarketFunctionality.verifySaudiMarketFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_SaudiMarket_Functionality",
                    "Error on Verify_SaudiMarket_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
