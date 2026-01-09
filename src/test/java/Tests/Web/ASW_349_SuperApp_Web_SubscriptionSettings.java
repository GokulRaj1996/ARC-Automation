package Tests.Web;

import Report.ReportManager;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;

public class ASW_349_SuperApp_Web_SubscriptionSettings extends BaseTestWeb {
    @Test(priority = 1)
    public void asw560AddHoldingtoWatchList() {
        String scriptname = this.getClass().getName();
        try {
            ReportManager.CreateResultFile("ASW_349_SuperApp_Web_SubscriptionSettings",scriptname);
            landingPage.clickUserAvatar();
            landingPage.clickSettingsButtton();
            settingsPage.clickSubscriptionsSetting();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ASW_349_SuperApp_Web_SubscriptionSettings",
                    "Error on ASW_349_SuperApp_Web_SubscriptionSettings: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
